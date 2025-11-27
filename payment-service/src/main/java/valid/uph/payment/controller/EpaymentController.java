package valid.uph.payment.controller;

import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.ReversalPaymentRequest;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.ReversalResponse;
import valid.uph.payment.model.properties.PaymentServiceProperties;
import valid.uph.payment.model.request.DokuNotifyRequest;
import valid.uph.payment.model.request.InquiryRequest;
import valid.uph.payment.model.request.PaymentRequest;
import valid.uph.payment.model.response.BaseValueResponse;
import valid.uph.payment.service.EpaymentService;
import valid.uph.payment.service.impl.UspPaymentEpaymentOcsModifService;
import valid.uph.payment.service.impl.UspReversalService;

/**
 * Epayment Controller Class.
 */
@RestController
@RequestMapping("/epayment")
@RequiredArgsConstructor
public class EpaymentController {

    private static final Logger logger = LoggerFactory.getLogger(PaymentController.class);

    private final PaymentServiceProperties properties;
    private final UspReversalService uspReversalService;

    private final EpaymentService epaymentService;
    private final UspPaymentEpaymentOcsModifService uspPaymentEpaymentOcsModifService;

    @PostMapping("/inquiry")
    public ResponseEntity<BaseValueResponse> inquiry(
        @RequestHeader("x-api-key") String apiKeyFromHeader, @RequestBody InquiryRequest request) {
        logger.info("API called for inquiry with requestId: " + request.getRequestId());

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        return ResponseEntity.ok(epaymentService.handleInquiry(request));
    }

    @PostMapping("/payment")
    public ResponseEntity<BaseValueResponse> payment(
        @RequestHeader("x-api-key") String apiKeyFromHeader, @RequestBody PaymentRequest request) {
        logger.info("API called for payment with requestId: " + request.getRequestId());

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        return ResponseEntity.ok(epaymentService.processPayment(request, "AUTO POSTING"));
    }

    @PostMapping("/payment-manual")
    public ResponseEntity<BaseValueResponse> manualPayment(
        @RequestHeader("x-api-key") String apiKeyFromHeader, @RequestBody PaymentRequest request) {
        logger.info("API called for payment with requestId: " + request.getRequestId());

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        return ResponseEntity.ok(epaymentService.processPayment(request, "MANUAL POSTING"));
    }

    @PostMapping("/reverse-payment")
    public ResponseEntity<BaseValueResponse<ReversalResponse>> reversePayment(
        @RequestHeader("x-api-key") String apiKeyFromHeader, @RequestBody ReversalPaymentRequest request) {

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        return ResponseEntity.ok(uspReversalService.mainProcess(request));
    }

    @PostMapping("/reverse-payment-manual")
    public ResponseEntity<BaseValueResponse> reversePaymentManual(
        @RequestHeader("x-api-key") String apiKeyFromHeader, @RequestBody ReversalPaymentRequest request) {

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }
        System.out.println("test");
        return ResponseEntity.ok(uspReversalService.mainProcess(request));
    }

    @PostMapping("/doku/notify")
    public ResponseEntity<BaseValueResponse> notify(
        @RequestHeader("x-api-key") String apiKeyFromHeader,
        @RequestBody DokuNotifyRequest request) throws Exception {
        logger.info("API called for doku-notify with requestId: " + request.getRequestId());

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        return ResponseEntity.ok(epaymentService.handleDokuNotify(request));
    }

    @PostMapping("/doku/check-status")
    public ResponseEntity<BaseValueResponse> checkStatus(
        @RequestHeader("x-api-key") String apiKeyFromHeader) throws Exception {
        logger.info("API called for doku-check-status");

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        return ResponseEntity.ok(epaymentService.checkStatus());
    }
}
