package valid.uph.payment.service.impl;

import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.minio.MinioClient;
import io.opentelemetry.instrumentation.annotations.WithSpan;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.stereotype.Component;
import valid.uph.payment.config.RabbitConfig;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPePrequestMessage;
import valid.uph.payment.model.request.DokuNotifyRequest;
import valid.uph.payment.model.response.BaseValueResponse;
import valid.uph.payment.repository.SystemParameterEpaymentRepository;

@Component
@RequiredArgsConstructor
public class PaymentQueueProcessor {

    private final AtomicBoolean isRunningPayment = new AtomicBoolean(false);
    private final AtomicBoolean isRunningDoku = new AtomicBoolean(false);
    private final AtomicBoolean existsFailedPayment = new AtomicBoolean(false);
    private static final Logger logger = LoggerFactory.getLogger(PaymentQueueProcessor.class);

    private final RabbitTemplate rabbitTemplate;
    private final SystemParameterEpaymentRepository systemParameterEpaymentRepository;
    private final UspPaymentEpaymentOcsModifService uspPaymentEpaymentOcsModifService;
    private final DokuService dokuService;
    private final ObjectMapper objectMapper;
    private final MinioClient minioClient;

    @WithSpan(value = "syb span")
    public void processPaymentQueue() {
        if (!isRunningPayment.compareAndSet(false, true)) {
            return;
        }

        boolean paymentSuccess = false;
        UspPePrequestMessage paymentRequest = null;
        boolean shouldInsertFailedPayments = false;
        List<UspPePrequestMessage> requestMessages = new ArrayList<>();
        
        try {
            paymentRequest =
                (UspPePrequestMessage) rabbitTemplate.receiveAndConvert(RabbitConfig.PAYMENT_QUEUE);

            if (paymentRequest == null) {
                paymentSuccess = true;
                return;
            }
            logger.info("Payment Request Message: {}", paymentRequest);

            // if (paymentRequest.getRetryCount() >= Math.toIntExact(systemParameterEpaymentRepository.getBatasRetry())) {
            if (paymentRequest.getRetryCount() >= 5) {
                logger.info("Skipping message for student {} due to retry limit.",
                    paymentRequest.getStudentId());
                paymentSuccess = true;
                return;
            }

            logger.info("Processing payment for student: {}", paymentRequest.getStudentId());
            uspPaymentEpaymentOcsModifService.mainProcess(paymentRequest);

            paymentSuccess = true;
        } catch (Exception e) {
            logger.error("Error processing payment for student {}: {}",
                paymentRequest != null ? paymentRequest.getStudentId() : "unknown",
                e.getMessage(), e);
        } finally {
            
            isRunningPayment.set(false);
            
            if (!paymentSuccess && paymentRequest != null) {
                try {
                    List<UspPePrequestMessage> failedPayment = new ArrayList<>();
                    failedPayment.add(paymentRequest);
                    LogService.appendFailedPayments(minioClient, failedPayment);
                    logger.error("Logging to Minio for failed payment student: {}",
                        paymentRequest.getStudentId());
                } catch (Exception e) {
                    logger.error("Logging to Minio for failed payment student: {}", paymentRequest.getStudentId());
                    logger.error("Logging to Minio for failed payment student failed : {}", paymentRequest.getStudentId());
                }
                existsFailedPayment.set(true);

                requestMessages = LogService.readAndClearFailedPayments(minioClient);
                if (!requestMessages.isEmpty() && existsFailedPayment.compareAndSet(true, false)) {
                    shouldInsertFailedPayments = true;
                }
            }
        }

        if (shouldInsertFailedPayments) {
            try {
                uspPaymentEpaymentOcsModifService.insertFailedPayment(requestMessages);
            } catch (Exception e) {
                logger.info("Inserting fail payment failed, re-inserting to minio");
                existsFailedPayment.set(true);
                LogService.appendFailedPayments(minioClient, requestMessages);
            }
        }
    }

    @WithSpan(value = "doku span")
    public void processDokuQueue() {
        if (!isRunningDoku.compareAndSet(false, true)) {
            return;
        }

        Object rawMessage = null;
        try {
            rawMessage = rabbitTemplate.receiveAndConvert(RabbitConfig.DOKU_QUEUE);

            if (rawMessage == null) {
                return;
            }

            if (!(rawMessage instanceof Map<?, ?>)) {
                logger.warn("Unexpected message type: {}", rawMessage.getClass());
                return;
            }

            Map<String, Object> messageMap = (Map<String, Object>) rawMessage;
            logger.debug("Received map: {}", messageMap);

            Object dataObj = messageMap.get("data");
            if (dataObj == null) {
                logger.warn("Message skipped: 'data' field missing.");
                return;
            }

            String rawData = dataObj.toString();
            JsonNode dataNode = objectMapper.readTree(rawData);
            logger.info("Parsed dataNode: {}", dataNode);

            JsonNode bodyNode = dataNode.get("body");


            if (bodyNode != null && !bodyNode.isNull()) {
                JsonNode headerNode = dataNode.get("headers");
                logger.info("header doku message: {}", headerNode);
                DokuNotifyRequest request =
                    objectMapper.convertValue(bodyNode, DokuNotifyRequest.class);

                boolean reQueued = false;
                BaseValueResponse response = null;
                try {
                    logger.info("THERE IS DOKU MESSAGE: {}", request);

                    if(request.isAllFieldsNull()){
                        logger.info("Skipping message for null");
                    }else{
                        response = dokuService.notify(request);
                    }
                } catch (Exception e) {
                    logger.error("Error while processing request: {}", e.getMessage(), e);
                    reQueued = true;
                }

                // if (paymentRequest.getRetryCount() >= Math.toIntExact(systemParameterEpaymentRepository.getBatasRetry())) {
                if ((response != null && !response.getSuccess().booleanValue() || reQueued) &&
                    request.getRetry() < 5) {
                    request.setRetry(request.getRetry() + 1);
                    dokuService.addPaymentQueue(request);
                    logger.info("Re-Adding Doku To Queue");
                }
            } else {
                logger.warn("Message skipped: body is missing or empty. Full message: {}", rawData);
            }

        } catch (Exception e) {
            logger.error("Failed to process message: {}", e.getMessage(), e);
            logger.error("Problematic message: {}", rawMessage);
        } finally {
            isRunningDoku.set(false);
        }
    }

    @WithSpan(value = "doku span")
    public void processHitCheckStatus() {
        if (!isRunningDoku.compareAndSet(false, true)) {
            return;
        }

        try {
            BaseValueResponse response = null;
            try {
                logger.info("THERE IS CHECK-STATUS MESSAGE");
                response = dokuService.checkStatus();
                logger.info("Check status processed : {} {}", response.getSuccess(),
                    response.getMessage());
            } catch (Exception e) {
                logger.error("Error while processing request: {}", e.getMessage(), e);
            }
        } catch (Exception e) {
            logger.error("Failed to process message: {}", e.getMessage(), e);
        } finally {
            isRunningDoku.set(false);
        }
    }
}
