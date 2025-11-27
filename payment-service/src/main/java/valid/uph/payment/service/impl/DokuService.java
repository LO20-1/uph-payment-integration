package valid.uph.payment.service.impl;

import com.fasterxml.jackson.databind.ObjectMapper;
import io.minio.MinioClient;
import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import javax.xml.parsers.DocumentBuilder;
import javax.xml.parsers.DocumentBuilderFactory;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.amqp.rabbit.core.RabbitTemplate;
import org.springframework.core.ParameterizedTypeReference;
import org.springframework.http.CacheControl;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.w3c.dom.Document;
import org.w3c.dom.Element;
import org.w3c.dom.Node;
import org.w3c.dom.NodeList;
import valid.uph.payment.config.RabbitConfig;
import valid.uph.payment.enums.MessageEnum;
import valid.uph.payment.helper.HashHelper;
import valid.uph.payment.model.dto.DokuChannelDto;
import valid.uph.payment.model.dto.PsEmailAddressDto;
import valid.uph.payment.model.dto.PsPaymentTblDto;
import valid.uph.payment.model.dto.PsPersonalDataDto;
import valid.uph.payment.model.dto.PsSfEpayDetDto;
import valid.uph.payment.model.dto.PsSfTrxDokuDto;
import valid.uph.payment.model.dto.PsSfVendorMstDto;
import valid.uph.payment.model.dto.PsSfWpDatVwDto;
import valid.uph.payment.model.dto.PsSfWpMthddetDto;
import valid.uph.payment.model.dto.PsSfWpPayChannelDto;
import valid.uph.payment.model.dto.SuspectDto;
import valid.uph.payment.model.dto.TransactionMasterDto;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.ReversePaymentRequest;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.UspPepTransaction;
import valid.uph.payment.model.properties.OpcServiceProperties;
import valid.uph.payment.model.request.CheckStatusRequest;
import valid.uph.payment.model.request.DokuNotifyRequest;
import valid.uph.payment.model.request.InquiryRequest;
import valid.uph.payment.model.request.PaymentRequest;
import valid.uph.payment.model.request.TrxDokuRequest;
import valid.uph.payment.model.request.UpdateDokuStatusRequest;
import valid.uph.payment.model.request.WebPayLogRequest;
import valid.uph.payment.model.request.WpReversalRequest;
import valid.uph.payment.model.response.BaseValueResponse;
import valid.uph.payment.model.response.InquiryResponse;
import valid.uph.payment.model.response.PaymentResponse;

@Service
@RequiredArgsConstructor
public class DokuService {

    private static final Logger logger = LoggerFactory.getLogger(DokuService.class);

    private final OpcServiceProperties opcServiceProperties;
    private final ObjectMapper objectMapper;
    private final MinioClient minioClient;
    private final EmailService emailService;
    private final RestTemplate restTemplate;
    private final HttpCallService httpCallService;
    private final RabbitTemplate rabbitTemplate;

    public BaseValueResponse notify(DokuNotifyRequest request) throws Exception {
        logger.info(
            "====================================================================================");
        logger.info("Starting doku process for merchantId: {}", request.getTransIdMerchant());

        BaseValueResponse response = new BaseValueResponse();
        response.setSuccess(false);
        List<TransactionMasterDto> transactionMasterDtoList = new ArrayList<>();
        List<PsSfWpMthddetDto> psSfWpMthddetDtoList = new ArrayList<>();
        List<DokuChannelDto> dokuChannelDtoList = new ArrayList<>();
        List<PsSfTrxDokuDto> psSfTrxDokuDtoList = new ArrayList<>();
        List<PsSfWpDatVwDto> psSfWpDatVwDtoList = new ArrayList<>();
        List<PsSfEpayDetDto> psSfEpayDetDtoList = new ArrayList<>();
        List<PsEmailAddressDto> psEmailAddressDtoList = new ArrayList<>();
        List<PsSfWpPayChannelDto> psSfWpPayChannelDtoList = new ArrayList<>();
        List<String> feeDescr = new ArrayList<>();
        List<BigDecimal> feeAmount = new ArrayList<>();
        LocalDateTime now = LocalDateTime.now();
        String logdate = now.format(DateTimeFormatter.ofPattern("dd-MMMM-yyyy HH:mm:ss"));

        if (request.getTransIdMerchant() == null || request.getAmount() == null ||
            request.getWords() == null || request.getResultMsg() == null ||
            request.getVerifyStatus() == null) {

            String fileName = request.getTransIdMerchant() + "_" +
                now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + "_TRXDOKU_FAILED";

            String content =
                "Date created: " + logdate + "\t\t\n" + "Transaction No./Transaction ID: " +
                    request.getTransIdMerchant() + "\n" + "State: ERROR\n" +
                    "Message: BAD HTTP POST DATA FOUND. SERVER-SIDE VALIDATION FAILS.\n";
            logger.info(content);
            logToFile(content, fileName, "fail");
        }

        String orderNumber = request.getTransIdMerchant();
        assert request.getAmount() != null;
        String amountStr = request.getAmount();
        BigDecimal totalAmount = new BigDecimal(amountStr != null ? amountStr : "0.00").setScale(2,
            RoundingMode.HALF_UP);
        String words = request.getWords();
        String status = request.getResultMsg();
        String verifyStatus = request.getVerifyStatus();
        String mallId = null;

        // Fetch transaction master from opcs
        String OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();
        String PAYMENT_BASE_URL = opcServiceProperties.getPaymentUrl();

        // get master transaction using ordernumber
        String urlQuery = String.format("/opcs/sysadm/trxmaster/doku-transactions/%s", orderNumber);

        transactionMasterDtoList =
            httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
                });

        if (transactionMasterDtoList == null || transactionMasterDtoList.isEmpty()) {
            String fileName = request.getTransIdMerchant() + "_" +
                now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + "_TRXDOKU_FAILED";

            String content =
                "Date created: " + logdate + "\t\t\n" + "Transaction No./Transaction ID: " +
                    request.getTransIdMerchant() + "\n" + "State: ERROR\n" +
                    "Message: TRANSACTION NOT FOUND IN PS_U_SF_TRX_MASTER";

            logger.info(content);
            logToFile(content, fileName, "fail");
            logger.info("Doku Proccess stopping for merchant {} TRANSACTION NOT FOUND",
                request.getTransIdMerchant());
            logger.info(
                "====================================================================================");
            return response;
        }

        if (transactionMasterDtoList.isEmpty()) {
            logger.info("Doku Proccess stopping for merchant {} TRANSACTION DTO LIST EMPTY",
                request.getTransIdMerchant());
            logger.info(
                "====================================================================================");
            return response;
        }

        TransactionMasterDto transaction = transactionMasterDtoList.get(0);
        mallId = transaction.getCaId();
        String institution = transaction.getBusinessUnit();
        String studentId = transaction.getEmplid();
        String paymentMethodId = transaction.getPaymentMethodId();
        String paymentChannelName = transaction.getDescription();
        String actFlag = "A";
        String caId = null;

        // Fetch U_CAID from opcs
        urlQuery =
            String.format("/opcs/sysadm/mthddet/get-caid?flag=%s&paymentMethodId=%s", actFlag,
                paymentMethodId);

        psSfWpMthddetDtoList =
            httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
                });

        if (psSfWpMthddetDtoList != null) {
            if (!psSfWpMthddetDtoList.isEmpty()) {
                caId = psSfWpMthddetDtoList.get(0).getCaId();
            }
        }

        // Fetch Channel id from opcs (PS_U_SF_VENDOR_MST)
        urlQuery = String.format("/opcs/sysadm/sfcaid/channelid?institution=%s&caId=%s&flag=%s",
            institution, mallId, actFlag);

        dokuChannelDtoList =
            httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
                });

        String inqChannelId = null;
        String sharedKey = null;
        String wordsGenerate = null;

        if (dokuChannelDtoList != null) {
            if (!dokuChannelDtoList.isEmpty()) {
                DokuChannelDto source = dokuChannelDtoList.get(0);

                inqChannelId = source.getChannelId();
                sharedKey = source.getSharedKey();
                String totalAmountString = (totalAmount != null) ? totalAmount.toString() : "0.00";
                wordsGenerate = HashHelper.generatePaymentHash(totalAmountString, mallId, sharedKey,
                    orderNumber, status, verifyStatus);
                logger.info("words component {} {} {} {} {} {}", totalAmountString, mallId,
                    sharedKey, orderNumber, status, verifyStatus);
            }
        }

        if (words.equals(wordsGenerate)) {
            logger.info("words hash is a match - and already exists");
            Long effseq = 1L;

            // fetch current transaction from PS_SF_DOKU_TRX
            urlQuery = String.format(
                "/opcs/sysadm/dokutrx/current-trx?trxId=%s&sessionId=%s&amount=%s&effSeq=%s",
                orderNumber, request.getSessionId().trim(), totalAmount.stripTrailingZeros(),
                effseq);

            psSfTrxDokuDtoList =
                httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery, HttpMethod.GET, null,
                    new ParameterizedTypeReference<>() {
                    });

            if (psSfTrxDokuDtoList == null || psSfTrxDokuDtoList.isEmpty()) {
                String fileName = request.getTransIdMerchant() + "_" +
                    now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + "_TRXDOKU_FAILED";

                String content =
                    "Date created: " + logdate + "\t\t\n" + "Transaction No./Transaction ID: " +
                        request.getTransIdMerchant() + "\n" + "State: ERROR\n" +
                        "Message: TRANSACTION NOT FOUND IN PS_U_SF_TRX_DOKU (WITH CONDITION WHERE EFFSEQ = 1 TO INDICATE REQUEST PAYMENT RECORD EXISTS IN PS_U_SF_TRX_DOKU)\n";

                logger.info(content);
                logToFile(content, fileName, "fail");
                // fillFinalResult();
            } else {
                logger.info("OPCS data psSfTrxDokuDtoList is not empty");
                PsSfTrxDokuDto trxDoku = psSfTrxDokuDtoList.get(0);

                BigDecimal amountDifference =
                    trxDoku.getAmountDiff().setScale(2, BigDecimal.ROUND_HALF_UP)
                        .stripTrailingZeros();

                // fetch the current but the latest transaction from PS_SF_DOKU_TRX
                urlQuery =
                    String.format("/opcs/sysadm/dokutrx/current-max-trx?trxId=%s", orderNumber);

                psSfTrxDokuDtoList.clear();

                psSfTrxDokuDtoList =
                    httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery, HttpMethod.GET, null,
                        new ParameterizedTypeReference<>() {
                        });

                if (psSfTrxDokuDtoList != null) {
                    logger.info("psSfTrxDokuDtoList is not null");
                    if (!psSfTrxDokuDtoList.isEmpty()) {
                        logger.info("psSfTrxDokuDtoList is empty");
                        trxDoku = psSfTrxDokuDtoList.get(0);

                        effseq = trxDoku.getEffectiveSequence() + 1L;

                        fillEmptyRequest(request);

                        // create new doku transaction on PS_SF_DOKU_TRX
                        urlQuery = "/opcs/sysadm/dokutrx/create";

                        TrxDokuRequest dokuRequest =
                            prepareDokuTrxRequest(request, orderNumber, effseq, words, totalAmount);

                        PsSfTrxDokuDto dokuTrx =
                            httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery,
                                HttpMethod.POST, dokuRequest, new ParameterizedTypeReference<>() {
                                });


                        // create new log after creating doku transaction on PS_WEB_PAYLOG
                        urlQuery = "/opcs/sysadm/webpaylog/create";

                        String urlNotify = prepareNotifyUrl(PAYMENT_BASE_URL);
                        Boolean isLogged = false;

                        WebPayLogRequest webPayLogRequest =
                            prepareWebPayLogRequest(mallId, studentId, "Notify - DOKU",
                                request.getRespondCode(), urlNotify, orderNumber);

                        isLogged = httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery,
                            HttpMethod.POST, webPayLogRequest, new ParameterizedTypeReference<>() {
                            });

                        if (isLogged != null) {
                            if (isLogged) {
                                logger.info("webpaylog is successfully logged");
                                String fileName = request.getTransIdMerchant() + "_" +
                                    now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                                    "_TRXDOKU_WEBPAYLOG";

                                StringBuilder contentBuilder = new StringBuilder();
                                contentBuilder.append("NOTIFY LOG - DOKU").append(System.lineSeparator());
                                contentBuilder.append("Date created: ").append(logdate).append(System.lineSeparator());
                                contentBuilder.append("PARAMETERS RECEIVED FROM DOKU ARE AS FOLLOWS").append(System.lineSeparator());
                                contentBuilder.append(System.lineSeparator());
                                contentBuilder.append("TRANSIDMERCHANT :   ").append(request.getTransIdMerchant()).append(System.lineSeparator());
                                contentBuilder.append("AMOUNT          :   ").append(totalAmount.toString()).append(System.lineSeparator());
                                contentBuilder.append("WORDS           :   ").append(words).append(System.lineSeparator());
                                contentBuilder.append("STATUSTYPE      :   ").append(status).append(System.lineSeparator());
                                contentBuilder.append("RESPONSECODE    :   ").append(request.getRespondCode()).append(System.lineSeparator());
                                contentBuilder.append("APPROVALCODE    :   ").append(request.getApprovalCode()).append(System.lineSeparator());
                                contentBuilder.append("RESULTMSG       :   ").append(request.getResultMsg()).append(System.lineSeparator());
                                contentBuilder.append("PAYMENTCHANNEL  :   ").append(request.getPaymentChannel()).append(System.lineSeparator());
                                contentBuilder.append("PAYMENTCODE     :   ").append(request.getPaymentCode()).append(System.lineSeparator());
                                contentBuilder.append("SESSIONID       :   ").append(request.getSessionId()).append(System.lineSeparator());
                                contentBuilder.append("BANK            :   ").append(request.getBank()).append(System.lineSeparator());
                                contentBuilder.append("MCN             :   ").append(request.getMcn()).append(System.lineSeparator());
                                contentBuilder.append("PAYMENTDATETIME :   ").append(request.getPaymentDateTime()).append(System.lineSeparator());
                                contentBuilder.append("VERIFYID        :   ").append(request.getVerifyId()).append(System.lineSeparator());
                                contentBuilder.append("VERIFYSCORE     :   ").append(request.getVerifyScore()).append(System.lineSeparator());
                                contentBuilder.append("VERIFYSTATUS    :   ").append(request.getVerifyStatus()).append(System.lineSeparator());

                                String content = contentBuilder.toString();
                                logger.info(content);
                                logToFile(content, fileName, "webpaylog");
                            }
                        }

                        // fetch PsSfWpDatVw by emplid
                        urlQuery = String.format("/opcs/sysadm/wpdat/%s", studentId);

                        psSfWpDatVwDtoList =
                            httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery,
                                HttpMethod.GET, null, new ParameterizedTypeReference<>() {
                                });

                        String name = null;
                        String acadProgDescr = null;
                        String acadCareer = null;
                        if (psSfWpDatVwDtoList != null) {
                            if (!psSfWpDatVwDtoList.isEmpty()) {
                                PsSfWpDatVwDto psSfWpDatVwDto = psSfWpDatVwDtoList.get(0);

                                name = psSfWpDatVwDto.getName();
                                acadProgDescr = psSfWpDatVwDto.getDescr();
                                acadCareer = psSfWpDatVwDto.getAcadCareer();
                            }
                        }

                        // fetch PsSfEpayDet by emplid
                        urlQuery = String.format("/opcs/sysadm/epaydet/%s", studentId);

                        psSfEpayDetDtoList =
                            httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery,
                                HttpMethod.GET, null, new ParameterizedTypeReference<>() {
                                });

                        if (psSfEpayDetDtoList != null) {
                            if (!psSfEpayDetDtoList.isEmpty()) {
                                for (PsSfEpayDetDto epay : psSfEpayDetDtoList) {
                                    feeDescr.add(epay.getDescr());
                                    feeAmount.add(epay.getUsfFaAmt());
                                }
                            }
                        }

                        // fetch extra admin from PS_SF_DOKU_TRX
                        urlQuery =
                            String.format("/opcs/sysadm/dokutrx/extra-admin?trxId=%s&effseq=%s",
                                orderNumber, effseq);

                        psSfTrxDokuDtoList.clear();

                        psSfTrxDokuDtoList =
                            httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery,
                                HttpMethod.GET, null, new ParameterizedTypeReference<>() {
                                });

                        BigDecimal extraAdminFee = null;
                        if (psSfTrxDokuDtoList != null) {
                            if (!psSfTrxDokuDtoList.isEmpty()) {
                                PsSfTrxDokuDto dokuDto = psSfTrxDokuDtoList.get(0);

                                extraAdminFee = dokuDto.getAmountDiff();
                            }
                        }

                        // fetch email using emplid
                        urlQuery =
                            String.format("/opcs/sysadm/email/find-email?emplid=%s&prefFlag=%s",
                                studentId, "Y");

                        psEmailAddressDtoList =
                            httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery,
                                HttpMethod.GET, null, new ParameterizedTypeReference<>() {
                                });

                        String emailAddr = null;
                        if (psEmailAddressDtoList != null) {
                            if (!psEmailAddressDtoList.isEmpty()) {
                                PsEmailAddressDto emailAddressDto = psEmailAddressDtoList.get(0);

                                emailAddr = emailAddressDto.getEmailAddr();
                            }
                        }

                        // fetch channel using caid
                        urlQuery = String.format(
                            "/opcs/sysadm/wppaychannel/find-channel?caId=%s&payChannel=%s&flag=%s",
                            mallId, request.getPaymentChannel(), "A");

                        psSfWpPayChannelDtoList =
                            httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery,
                                HttpMethod.GET, null, new ParameterizedTypeReference<>() {
                                });

                        String channelId = null;
                        if (psSfWpPayChannelDtoList != null) {
                            if (!psSfWpPayChannelDtoList.isEmpty()) {

                                PsSfWpPayChannelDto channelDto = psSfWpPayChannelDtoList.get(0);

                                channelId = channelDto.getChannelId();
                            }
                        }

                        if (status.equals("SUCCESS")) {
                            logger.info("request status is success");
                            // fetch channel using caid
                            urlQuery = "/epayment/inquiry";

                            InquiryRequest inquiryRequest =
                                prepareInquiryRequest(studentId, caId, inqChannelId);

                            InquiryResponse inquiryResponse = null;

                            try {
                                logger.info("Starting inquiry request : " + inquiryRequest);
                                BaseValueResponse baseValueResponse =
                                    httpCallService.invokeOpcsService(PAYMENT_BASE_URL, urlQuery,
                                        HttpMethod.POST, inquiryRequest,
                                        new ParameterizedTypeReference<>() {
                                        });

                                inquiryResponse =
                                    extractValueAs(baseValueResponse, InquiryResponse.class);
                            } catch (Exception ex) {
                                logger.info("sending failed inquiry process by email");
                                emailService.sendEmailFail(institution, acadCareer, "N",
                                    orderNumber,
                                    paymentChannelName, name, studentId, acadProgDescr, totalAmount,
                                    feeDescr, feeAmount, extraAdminFee, emailAddr);
                            }

                            // success inquiry, save the log
                            urlQuery = "/opcs/sysadm/webpaylog/create";

                            logger.info("Raw Inquuiry Response: {}", inquiryResponse);

                            String rc = (inquiryResponse != null &&
                                inquiryResponse.getResponCode() != null) ?
                                inquiryResponse.getResponCode() : "33";
                            WebPayLogRequest inquiryLogRequest =
                                prepareWebPayLogRequest(mallId, studentId,
                                    "Payment Service API - Inquiry", rc, " ", orderNumber);

                            isLogged = false;

                            try {
                                isLogged =
                                    httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery,
                                        HttpMethod.POST, inquiryLogRequest,
                                        new ParameterizedTypeReference<>() {
                                        });
                            } catch (Exception ex) {
                                String fileName = request.getTransIdMerchant() + "_" +
                                    now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                                    "_TRXDOKU_INQUIRY_FAILED";

                                String content = "Date created: " + logdate + "\t\t\n" +
                                    "Transaction No./Transaction ID: " +
                                    request.getTransIdMerchant() + "\n" + "State: GAGAL INQUIRY\n" +
                                    "Message: " + ex.getMessage() + "\n";

                                logger.info(content);
                                logToFile(content, fileName, "fail");
                            }

                            if (inquiryResponse != null) {
                                logger.info("Inquiry response: {}",
                                    inquiryResponse.getResponCode());
                                if (inquiryResponse.getResponCode().equals("00")) {
                                    if (request.getPaymentDateTime() == null ||
                                        request.getPaymentDateTime().trim().isEmpty()) {

                                        String formattedDateTime = getFormattedDateTime(now);

                                        request.setPaymentDateTime(formattedDateTime);
                                    }

                                    String paymentDate =
                                        request.getPaymentDateTime().substring(0, 8);
                                    String paymentHour = request.getPaymentDateTime().substring(8);
                                    BigDecimal originalAmount =
                                        totalAmount.subtract(amountDifference)
                                            .setScale(2, RoundingMode.HALF_UP);

                                    PaymentResponse paymentResponse = null;
                                    PaymentRequest paymentRequest;

                                    logger.info("starting payment process");
                                    if (name.matches(
                                        ".*( ['][\\w]+|[\\w]+['] |[\\w]+['][\\w]+).*")) {
                                        String escapedName = name.replace("'", "''");

                                        paymentRequest =
                                            preparePaymentRequest(studentId, escapedName,
                                                originalAmount, new BigDecimal(5000), orderNumber,
                                                paymentDate, paymentHour, caId, channelId);

                                    } else {
                                        paymentRequest =
                                            preparePaymentRequest(studentId, name, originalAmount,
                                                new BigDecimal(5000), orderNumber, paymentDate,
                                                paymentHour, caId, channelId);
                                    }
                                    logger.info(
                                        "finish preparing payment request & starting payment process");
                                    // calling payment
                                    urlQuery = "/epayment/payment";

                                    try {
                                        BaseValueResponse baseValueResponse =
                                            httpCallService.invokeOpcsService(PAYMENT_BASE_URL,
                                                urlQuery, HttpMethod.POST, paymentRequest,
                                                new ParameterizedTypeReference<>() {
                                                });

                                        paymentResponse = extractValueAs(baseValueResponse,
                                            PaymentResponse.class);
                                    } catch (Exception ex) {
                                        emailService.sendEmailFail(institution, acadCareer, "N",
                                            orderNumber, paymentChannelName, name, studentId,
                                            acadProgDescr, totalAmount, feeDescr, feeAmount,
                                            extraAdminFee, emailAddr);

                                        String fileName = request.getTransIdMerchant() + "_" +
                                            now.format(
                                                DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                                            "_TRXDOKU_PAYMENT_FAILED";

                                        String content = "Date created: " + logdate + "\t\t\n" +
                                            "Transaction No./Transaction ID: " +
                                            request.getTransIdMerchant() + "\n" +
                                            "State: GAGAL PAYMENT\n" + "Message: " +
                                            ex.getMessage() + "\n";

                                        logger.info(content);
                                        logToFile(content, fileName, "fail");
                                    }

                                    // success payment, save log
                                    urlQuery = "/opcs/sysadm/webpaylog/create";

                                    WebPayLogRequest paymentLogRequest =
                                        prepareWebPayLogRequest(mallId, studentId,
                                            "Payment Service API - Payment",
                                            paymentResponse.getResponCode(), " ", orderNumber);

                                    isLogged = false;
                                    Boolean rollback = false;

                                    try {
                                        isLogged = httpCallService.invokeOpcsService(OPCS_BASE_URL,
                                            urlQuery, HttpMethod.POST, paymentLogRequest,
                                            new ParameterizedTypeReference<>() {
                                            });
                                    } catch (Exception ex) {
                                        logger.info(String.format(
                                            "Error create webpay log with URL: " +
                                                ex.getMessage()));

                                        // if error then reverse
                                        rollback = true;

                                        emailService.sendEmailFail(institution, acadCareer, "N",
                                            orderNumber, paymentChannelName, name, studentId,
                                            acadProgDescr, totalAmount, feeDescr, feeAmount,
                                            extraAdminFee, emailAddr);

                                        String fileName = request.getTransIdMerchant() + "_" +
                                            now.format(
                                                DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                                            "_TRXDOKU_FAILED";

                                        String content = "Date created: " + logdate + "\t\t\n" +
                                            "Transaction No./Transaction ID: " +
                                            request.getTransIdMerchant() + "\n" +
                                            "State: ORACLE COMMIT ERROR\n" + "Message: " +
                                            ex.getMessage() + "\n";

                                        logToFile(content, fileName, "fail");
                                    }

                                    if (paymentResponse != null) {
                                        if (paymentResponse.getResponCode().equals("00")) {
                                            emailService.sendEmailSuccess(institution, acadCareer,
                                                "Y",
                                                orderNumber, paymentChannelName, name, studentId,
                                                acadProgDescr, totalAmount, feeDescr, feeAmount,
                                                extraAdminFee, emailAddr);

                                            response.setSuccess(true);
                                        } else {
                                            emailService.sendEmailFail(institution, acadCareer, "N",
                                                orderNumber, paymentChannelName, name, studentId,
                                                acadProgDescr, totalAmount, feeDescr, feeAmount,
                                                extraAdminFee, emailAddr);
                                        }


                                        if (paymentResponse.getResponCode().equals("00") &&
                                            rollback) {

                                            // calling reversal
                                            urlQuery = String.format("/epayment/reverse-payment");

                                            UspPepTransaction reversalResponse = null;

                                            ReversePaymentRequest reversalRequest =
                                                prepareReversalRequest(studentId, originalAmount,
                                                    orderNumber, caId, now);

                                            logger.info("Starting reversal process: {}",
                                                reversalRequest);
                                            try {
                                                BaseValueResponse baseValueResponse =
                                                    httpCallService.invokeOpcsService(
                                                        PAYMENT_BASE_URL, urlQuery, HttpMethod.POST,
                                                        reversalRequest,
                                                        new ParameterizedTypeReference<>() {
                                                        });

                                                reversalResponse = extractValueAs(baseValueResponse,
                                                    UspPepTransaction.class);
                                            } catch (Exception ex) {
                                                String fileName =
                                                    request.getTransIdMerchant() + "_" + now.format(
                                                        DateTimeFormatter.ofPattern(
                                                            "yyyyMMddHHmmss")) +
                                                        "_TRXDOKU_REVERSAL_FAILED";

                                                String content =
                                                    "Date created: " + logdate + "\t\t\n" +
                                                        "Transaction No./Transaction ID: " +
                                                        request.getTransIdMerchant() + "\n" +
                                                        "State: GAGAL REVERSAL\n" + "Message: " +
                                                        ex.getMessage() + "\n";

                                                logger.info(content);
                                                logToFile(content, fileName, "fail");
                                            }

                                            // TODO: need the respond code
                                            logger.info("checking for reversal response");
                                            if (reversalResponse != null) {

                                                // save reversal log
                                                urlQuery =
                                                    String.format("/opcs/sysadm/wpreversal/create");

                                                WpReversalRequest wpReversalRequest =
                                                    prepareWpReversalRequest(mallId, studentId,
                                                        orderNumber,
                                                        paymentResponse.getResponCode(),
                                                        "ROLLBACK - LAST INSERT FAILS, TABLE: PS_U_SF_WEBPAY_LOG");

                                                isLogged = false;

                                                try {
                                                    isLogged = httpCallService.invokeOpcsService(
                                                        OPCS_BASE_URL, urlQuery, HttpMethod.POST,
                                                        wpReversalRequest,
                                                        new ParameterizedTypeReference<>() {
                                                        });
                                                } catch (Exception ex) {
                                                    String fileName =
                                                        request.getTransIdMerchant() + "_" +
                                                            now.format(DateTimeFormatter.ofPattern(
                                                                "yyyyMMddHHmmss")) +
                                                            "_TRXDOKU_FAILED";

                                                    String content =
                                                        "Date created: " + logdate + "\t\t\n" +
                                                            "Transaction No./Transaction ID: " +
                                                            request.getTransIdMerchant() + "\n" +
                                                            "State: FAILS INSERT REVERSAL LOG\n" +
                                                            "Fails Insert Reversal Log to PS_U_SF_WP_REVERSL\n" +
                                                            "Message: " + ex.getMessage() + "\n";

                                                    logger.info(content);
                                                    logToFile(content, fileName, "fail");
                                                }
                                            }
                                        }
                                    }
                                }
                            } else {
                                logger.info("inquiry failed");
                                emailService.sendEmailFail(institution, acadCareer, "N",
                                    orderNumber, paymentChannelName, name, studentId, acadProgDescr,
                                    totalAmount, feeDescr, feeAmount, extraAdminFee, emailAddr);
                            }
                        } else {
                            emailService.sendEmailFail(institution, acadCareer, "N", orderNumber,
                                paymentChannelName, name, studentId, acadProgDescr, totalAmount,
                                feeDescr, feeAmount, extraAdminFee, emailAddr);

                            String fileName = request.getTransIdMerchant() + "_" +
                                now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                                "_TRXDOKU_FAILED";

                            String content = "Date created: " + logdate + "\t\t\n" +
                                "Transaction No./Transaction ID: " + request.getTransIdMerchant() +
                                "\n" + "State: ERROR\n" + "Message: STATUS IS " +
                                request.getStatusType() + " NOT SUCCESS.";

                            logger.info(content);
                            logToFile(content, fileName, "fail");
                        }
                    }
                }
            }
        } else {
            String fileName = request.getTransIdMerchant() + "_" +
                now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + "_TRXDOKU_FAILED";

            String content =
                "Date created: " + logdate + "\t\t\n" + "Transaction No./Transaction ID: " +
                    request.getTransIdMerchant() + "\n" + "State: ERROR" + "\n" +
                    "Message: PARAMETER WORDS DOES NOT MATCH. SERVER-SIDE VALIDATION FAILS.\n";


            logger.info(content);
            logToFile(content, fileName, "fail");
        }

        logger.info("Finshing doku process for merchantId: {}", request.getTransIdMerchant());
        logger.info(
            "====================================================================================");

        return response;
    }

    public <T> T extractValueAs(BaseValueResponse<?> response, Class<T> targetClass) {
        return objectMapper.convertValue(response.getValue(), targetClass);
    }

    private void logToFile(String content, String fileName, String type) throws Exception {
        logger.info("DOKU: Logging to File");
        LogService.logToMinio(minioClient, "uph-dev", fileName, content, type);
    }

    private String getFormattedDateTime(LocalDateTime time) {
        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss");
        String formattedDateTime = time.format(formatter);
        return formattedDateTime;
    }

    private WpReversalRequest prepareWpReversalRequest(String mallId, String studentId,
                                                       String orderNumber, String responCode,
                                                       String reason) {

        WpReversalRequest request = new WpReversalRequest();

        request.setCaId(mallId);
        request.setEmplId(studentId);
        request.setTransactionId(orderNumber);
        request.setResponseCode(responCode);
        request.setDescr254(reason);

        return request;
    }

    private ReversePaymentRequest prepareReversalRequest(String studentId,
                                                         BigDecimal originalAmount,
                                                         String orderNumber, String caId,
                                                         LocalDateTime now) {

        ReversePaymentRequest request = new ReversePaymentRequest();

        request.setEmplidParse(studentId);
        request.setTrxAmount(originalAmount);
        request.setSeqNum(orderNumber);
        request.setSofiCode(caId);
        request.setTrxDateTime(now);

        return request;
    }

    private String prepareNotifyUrl(String baseUrl) {
        // on the database there is area name /medan/notify, karawaci/notify, ...
        return baseUrl + "/notify";
//        String httpsHeader = request.getHeader("HTTPS");
//        int serverPort = request.getServerPort();
//
//        String protocol;
//        if (("on".equalsIgnoreCase(httpsHeader) || "1".equals(httpsHeader)) || serverPort == 443) {
//            protocol = "https://";
//        } else {
//            protocol = "http://";
//        }
//
//        String host = request.getHeader("Host");        // same as $_SERVER['HTTP_HOST']
//        String uri = request.getRequestURI();           // same as $_SERVER['REQUEST_URI']
//
//        return protocol + host + uri;
    }

    private PaymentRequest preparePaymentRequest(String studentId, String escapedName,
                                                 BigDecimal originalAmount, BigDecimal admin,
                                                 String orderNumber, String paymentDate,
                                                 String paymentHour, String caId,
                                                 String channelId) {

        DateTimeFormatter dateFormatter = DateTimeFormatter.ofPattern("yyyyMMdd");
        DateTimeFormatter timeFormatter = DateTimeFormatter.ofPattern("HHmmss");

        PaymentRequest request = new PaymentRequest();

        request.setStudentId(studentId);
        request.setNama(escapedName);
        request.setTrxAmount(originalAmount);
        request.setAdmin(admin);
        request.setTrxSeqNumber(orderNumber);
        request.setTglBayar(LocalDate.parse(paymentDate, dateFormatter));
        request.setJamBayar(LocalTime.parse(paymentHour, timeFormatter));
        request.setCaId(caId);
        request.setChannelCode(channelId);

        return request;
    }

    private InquiryRequest prepareInquiryRequest(String studentId, String caId,
                                                 String inqChannelId) {
        InquiryRequest request = new InquiryRequest();

        request.setStudentId(studentId);
        request.setCaId(caId);
        request.setChannelCode(inqChannelId);

        return request;
    }

    private WebPayLogRequest prepareWebPayLogRequest(String mallId, String studentId,
                                                     String eventName, String rc, String url,
                                                     String orderNumber) {

        WebPayLogRequest request = new WebPayLogRequest();
        request.setCaId(mallId);
        request.setEmplid(studentId);
        request.setTransactionId(orderNumber);
        request.setMsgEventData(eventName);
        request.setUrl(url);
        request.setResponseCode(rc);

        return request;
    }

    private TrxDokuRequest prepareDokuTrxRequest(DokuNotifyRequest source, String orderNumber,
                                                 Long effseq, String words,
                                                 BigDecimal totalAmount) {
        TrxDokuRequest request = new TrxDokuRequest();

        request.setTransactionId(orderNumber);
        request.setEffectiveDate(LocalDateTime.now());
        request.setEffectiveSequence(effseq);
        request.setWords(words);
        request.setAmount(totalAmount);
        request.setFromAmount(BigDecimal.ZERO);
        request.setAmountDiff(BigDecimal.ZERO);
        request.setInstitutionAcquirer("0");
        request.setTenor("0");
        request.setPromoId("0");

        request.setStatusLabel(source.getStatusType());
        request.setResponseCode(source.getRespondCode());
        request.setApprovalCode(source.getApprovalCode());
        request.setResultMessage(source.getResultMsg());

        request.setPaymentChannel(safeLong(source.getPaymentChannel()));
        request.setPaymentCode(source.getPaymentCode());
        request.setSessionId(source.getSessionId());
        request.setBankName(source.getBank());
        request.setCreditCard(source.getMcn());

        request.setPaymentDateTime(safeDateTime(source.getPaymentDateTime()));
        request.setVerifyId(source.getVerifyId());
        request.setScore(safeLong(source.getVerifyScore()));
        request.setVerifyStatus(source.getVerifyStatus());
        request.setDatetimeCreated(LocalDateTime.now());

        return request;
    }

    private Long safeLong(String value) {
        try {
            return (value == null || value.trim().isEmpty()) ? null : Long.valueOf(value.trim());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private LocalDateTime safeDateTime(String value) {
        try {
            return (value == null || value.trim().isEmpty()) ? null :
                LocalDateTime.parse(value.trim());
        } catch (Exception e) {
            return null;
        }
    }

    private void fillEmptyRequest(DokuNotifyRequest request) {
        if (request.getRespondCode() == null || request.getRespondCode().equals("")) {
            request.setRespondCode(" ");
        }
        if (request.getApprovalCode() == null || request.getApprovalCode().equals("")) {
            request.setApprovalCode(" ");
        }
        if (request.getPaymentChannel() == null || request.getPaymentChannel().equals("")) {
            request.setPaymentChannel(" ");
        }
        if (request.getPaymentCode() == null || request.getPaymentCode().equals("")) {
            request.setPaymentCode(" ");
        }
        if (request.getSessionId() == null || request.getSessionId().equals("")) {
            request.setSessionId(" ");
        }
        if (request.getBank() == null || request.getBank().equals("")) {
            request.setBank(" ");
        }
        if (request.getMcn() == null || request.getMcn().equals("")) {
            request.setMcn(" ");
        }
        if (request.getPaymentDateTime() == null || request.getPaymentDateTime().equals("")) {
            request.setPaymentDateTime(" ");
        }
        if (request.getVerifyId() == null || request.getVerifyId().equals("")) {
            request.setVerifyId(" ");
        }
        if (request.getVerifyScore() == null || request.getVerifyScore().equals("")) {
            request.setVerifyScore(" ");
        }
        if (request.getVerifyStatus() == null || request.getVerifyStatus().equals("")) {
            request.setVerifyStatus(" ");
        }
        if (request.getStatusType() == null || request.getStatusType().equals("")) {
            request.setStatusType(" ");
        }
        if (request.getResultMsg() == null || request.getResultMsg().equals("")) {
            request.setResultMsg(" ");
        }
        if (request.getPaymentCode() == null || request.getPaymentCode().equals("")) {
            request.setPaymentCode(" ");
        }
    }

    public BaseValueResponse checkStatus() throws Exception {
        logger.info(
            "====================================================================================");
        logger.info("Starting check status");
        BaseValueResponse result = new BaseValueResponse();

        List<SuspectDto> suspectDtoList = new ArrayList<>();

        String OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();
        String PAYMENT_BASE_URL = opcServiceProperties.getPaymentUrl();

        LocalDateTime now = LocalDateTime.now();
        String logdate = now.format(DateTimeFormatter.ofPattern("dd-MMMM-yyyy HH:mm:ss"));

        String urlQuery = "/opcs/sysadm/wpsuspect/find-suspect";

        suspectDtoList =
            httpCallService.invokeOpcsService(OPCS_BASE_URL, urlQuery, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
                });

        if (suspectDtoList != null) {
            if (!suspectDtoList.isEmpty()) {
                logger.info("suspectDto is empty");
                for (SuspectDto entity : suspectDtoList) {
                    String sharedKey = getSharedKey(entity.getInstitution(), "DOKU");
                    String input = entity.getCaId() + sharedKey + entity.getTransactionId();
                    String words = generateSha1(input);

                    CheckStatusRequest statusRequest = prepareCheckStatusRequest(entity, words);

                    Map<String, String> statusResult = hitCheckStatus(statusRequest);

                    if (!statusResult.get("STATUS").equals("FAILED")) {
                        if (statusResult.get("RESULTMSG").equals("SUCCESS")) {
                            String approvalCode = String.valueOf(statusResult.get("APPROVALCODE"));
                            String paymentCode = String.valueOf(statusResult.get("PAYMENTCODE"));
                            String bankNm = String.valueOf(statusResult.get("BANK"));
                            String originalAmount = String.valueOf(statusResult.get("AMOUNT"));

                            LocalDateTime paymentDateTime =
                                LocalDateTime.parse(statusResult.get("PAYMENTDATETIME").toString());
                            String formattedDate = getFormattedDateTime(paymentDateTime);

                            String paymentDate = formattedDate.substring(0, 10);
                            String paymentHour = formattedDate.substring(11);

                            List<PsPaymentTblDto> paymentTblDtoList =
                                getUnpostedPayment(entity.getTransactionId());

                            if (paymentTblDtoList == null) {
                                String url = "/epayment/inquiry";

                                InquiryRequest inquiryRequest =
                                    prepareInquiryRequest(entity.getEmplid(), entity.getCaId(),
                                        entity.getChannelId());

                                InquiryResponse inquiryResponse = null;

                                try {
                                    inquiryResponse =
                                        httpCallService.invokeOpcsService(PAYMENT_BASE_URL, url,
                                            HttpMethod.POST, inquiryRequest,
                                            new ParameterizedTypeReference<>() {
                                            });
                                } catch (Exception ex) {
                                    logger.info(
                                        String.format("Error occurred while posting inquiry : %s",
                                            ex.getMessage()));

                                    String fileName = entity.getEmplid() + "_" +
                                        now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                                        "_INQUIRY_FAILED";

                                    String content = "Date created: " + logdate + "\t\t\n" +
                                        "Transaction No./Transaction ID: " +
                                        entity.getTransactionId() + "\n" + "State: ERROR\n" +
                                        "GAGAL INQUIRY!\n" + "Message: " + ex.getMessage();

                                    logToFile(content, fileName, "check");
                                    result.setSuccess(false);
                                    result.setMessage(MessageEnum.INQUIRY_FAILED.getMessage());
                                }

                                if (inquiryResponse != null) {
                                    if (inquiryResponse.getResponCode().equals("00")) {
                                        PsPersonalDataDto personalDataDto =
                                            getPersonalData(entity.getEmplid());

                                        String name = "";

                                        if (personalDataDto != null) {
                                            name = personalDataDto.getName().replace("'", "");
                                        }

                                        PaymentRequest paymentRequest =
                                            preparePaymentRequest(entity.getEmplid(), name,
                                                new BigDecimal(inquiryResponse.getTrxAmount()),
                                                new BigDecimal(5000), entity.getTransactionId(),
                                                paymentDate, paymentHour, entity.getUcaId(),
                                                entity.getChannelId());

                                        url = "/epayment/payment";

                                        PaymentResponse paymentResponse = null;

                                        try {
                                            paymentResponse =
                                                httpCallService.invokeOpcsService(PAYMENT_BASE_URL,
                                                    url, HttpMethod.POST, paymentRequest,
                                                    new ParameterizedTypeReference<>() {
                                                    });
                                        } catch (Exception ex) {
                                            logger.info(String.format(
                                                "Error occurred while posting payment : %s",
                                                ex.getMessage()));

                                            String fileName = entity.getEmplid() + "_" + now.format(
                                                DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                                                "_PAYMENT_FAILED";

                                            String content = "Date created: " + logdate + "\t\t\n" +
                                                "Transaction No./Transaction ID: " +
                                                entity.getTransactionId() + "\n" +
                                                "State: ERROR\n" + "GAGAL PAYMENT!\n" +
                                                "Message: " + ex.getMessage();
                                            logger.info(content);
                                            logToFile(content, fileName, "check");
                                            result.setSuccess(false);
                                            result.setMessage(
                                                MessageEnum.PAYMENT_FAILED.getMessage());
                                        }

                                        if (paymentResponse != null) {
                                            if (paymentResponse.getResponCode().equals("00")) {
                                                Boolean isLogUpdated = updateWebPayLogStatus(
                                                    entity.getTransactionId());

                                                if (paymentCode == null) {
                                                    paymentCode = " ";
                                                }

                                                Boolean isTrxUpdated =
                                                    updateDokuTrxStatus(approvalCode, paymentCode,
                                                        bankNm, paymentDateTime,
                                                        entity.getTransactionId());

                                                if (isLogUpdated) {
                                                    if (isTrxUpdated) {
                                                        logger.info(
                                                            "SUCCESS UPDATED LOG AND TRX DOKU : " +
                                                                entity.getTransactionId());
                                                    } else {
                                                        logger.info("FAILED TRX DOKU : " +
                                                            entity.getTransactionId());
                                                    }
                                                } else {
                                                    logger.info("FAILED UPDATED LOG : " +
                                                        entity.getTransactionId());
                                                }

                                                result.setSuccess(true);
                                                result.setMessage(
                                                    MessageEnum.TRANSACTIONS_SUCCESS.getMessage());
                                            } else {
                                                logger.info("Payment Respond code : " +
                                                    paymentResponse.getResponCode() + " - " +
                                                    paymentResponse.getResponDescription());
                                                result.setSuccess(false);
                                                result.setMessage(
                                                    MessageEnum.PAYMENT_FAILED.getMessage());
                                            }

                                        } else {
                                            String fileName = entity.getTransactionId() + "_" +
                                                now.format(
                                                    DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                                                "_PAYMENT_NULL";

                                            String content = "Date created: " + logdate + "\t\t\n" +
                                                "Transaction No./Transaction ID: " +
                                                entity.getTransactionId() + "\n" +
                                                "State: NO DATA\n" +
                                                "PAYMENT IS NULL FOR THIS TRANSACTION!\n";

                                            logToFile(content, fileName, "check");
                                            result.setSuccess(false);
                                            result.setMessage(
                                                MessageEnum.PAYMENT_NULL.getMessage());
                                        }
                                    } else {
                                        logger.info("Inquiry Respond code : " +
                                            inquiryResponse.getResponCode() + " - " +
                                            inquiryResponse.getResponDescription());
                                        result.setSuccess(false);
                                        result.setMessage(MessageEnum.INQUIRY_FAILED.getMessage());
                                    }
                                } else {
                                    String fileName = entity.getTransactionId() + "_" +
                                        now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) +
                                        "_INQUIRY_NULL";

                                    String content = "Date created: " + logdate + "\t\t\n" +
                                        "Transaction No./Transaction ID: " +
                                        entity.getTransactionId() + "\n" + "State: NO DATA\n" +
                                        "INQUIRY IS NULL FOR THIS TRANSACTION!\n";
                                    logger.info(content);
                                    logToFile(content, fileName, "check");
                                    result.setSuccess(false);
                                    result.setMessage(MessageEnum.INQUIRY_NULL.getMessage());
                                }
                            }
                        } else {
                            logger.info(
                                "Status result : " + statusResult.get("RESPONSECODE") + " - " +
                                    statusResult.get("RESULTMSG") + " - " +
                                    statusResult.get("TRANSIDMERCHANT"));
                            result.setSuccess(false);
                            result.setMessage(MessageEnum.TRANSACTIONS_PENDING.getMessage());
                        }
                    } else {
                        String fileName = entity.getTransactionId() + "_" +
                            now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + "_FAILED";

                        String content = "Date created: " + logdate + "\t\t\n" +
                            "Transaction No./Transaction ID: " + entity.getTransactionId() + "\n" +
                            "State: ERROR\n" + "API RETURNED FAILED!\n";
                        logger.info(content);
                        logToFile(content, fileName, "check");
                        result.setSuccess(false);
                        result.setMessage(MessageEnum.TRANSACTIONS_FAILED.getMessage());
                    }
                }
            }
        } else {
            String fileName = now.format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss")) + "_NODATA";

            String content = "Date created: " + logdate + "\t\t\n" + "\n" + "State: NO DATA\n" +
                "NO SUSPECT TRANSACTION DATA\n";
            logger.info(content);
            logToFile(content, fileName, "check");
            result.setSuccess(true);
            result.setMessage(MessageEnum.NO_TRANSACTIONS_FOUND.getMessage());
        }
        logger.info("Finishing check status");
        logger.info(
            "====================================================================================");

        return result;
    }

    private Boolean updateDokuTrxStatus(String approvalCode, String paymentCode, String bankNm,
                                        LocalDateTime paymentDateTime, String transactionId) {

        String urlQuery = "/opcs/sysadm/dokutrx/update-status";

        UpdateDokuStatusRequest request =
            prepareUpdateDokuStatusRequest(approvalCode, paymentCode, bankNm, paymentDateTime);

        BaseValueResponse baseValueResponse =
            httpCallService.invokeOpcsService(opcServiceProperties.getOpcsUrl(), urlQuery,
                HttpMethod.POST, request, new ParameterizedTypeReference<>() {
                });

        if (baseValueResponse != null) {
            return (Boolean) baseValueResponse.getValue();
        }

        return false;
    }

    private UpdateDokuStatusRequest prepareUpdateDokuStatusRequest(String approvalCode,
                                                                   String paymentCode,
                                                                   String bankNm,
                                                                   LocalDateTime paymentDateTime) {

        UpdateDokuStatusRequest request = new UpdateDokuStatusRequest();

        request.setApprovalCode(approvalCode);
        request.setPaymentCode(paymentCode);
        request.setBankNm(bankNm);
        request.setPaymentDateTime(paymentDateTime);

        return request;
    }

    private Boolean updateWebPayLogStatus(String transactionId) {

        String OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();

        String url = String.format("/opcs/sysadm/webpaylog/update-status/%s", transactionId);

        Boolean updated =
            httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.POST, null,
                new ParameterizedTypeReference<>() {
                });

        if (updated != null) {
            return updated;
        }

        return false;
    }

    private PsPersonalDataDto getPersonalData(String emplid) {
        List<PsPersonalDataDto> psPersonalDataDtoList = new ArrayList<>();

        String OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();

        String url = String.format("/opcs/sysadm/personaldata/%s", emplid);

        psPersonalDataDtoList =
            httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
                });

        if (psPersonalDataDtoList != null) {
            if (!psPersonalDataDtoList.isEmpty()) {
                return psPersonalDataDtoList.get(0);
            }
        }

        return null;
    }

    private List<PsPaymentTblDto> getUnpostedPayment(String transactionId) {
        List<PsPaymentTblDto> psPaymentTblDtoList = new ArrayList<>();

        String OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();

        String url = String.format("/opcs/sysadm/payment/get-unposted/%s", transactionId);

        psPaymentTblDtoList =
            httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
                });

        return psPaymentTblDtoList;
    }

    private Map<String, String> hitCheckStatus(CheckStatusRequest statusRequest) {
        String url = "https://gts.doku.com/Suite/CheckStatus";
        logger.info("Requesting hit check status: {}", url);

        Map<String, String> resultMap = new HashMap<>();

        try {
            // Build form-data from request
            MultiValueMap<String, String> formData = new LinkedMultiValueMap<>();
            formData.add("MALLID", statusRequest.getMallId());
            formData.add("CHAINMERCHANT", statusRequest.getChainMerchant());
            formData.add("SESSIONID", statusRequest.getSessionId());
            formData.add("TRANSIDMERCHANT", statusRequest.getTransIdMerchant());
            formData.add("WORDS", statusRequest.getWords());
            formData.add("PAYMENTCHANNEL", statusRequest.getPaymentChannel());
            formData.add("CURRENCY", String.valueOf(statusRequest.getCurrency()));
            formData.add("PURCHASECURRENCY", String.valueOf(statusRequest.getPurchaseCurrency()));
            formData.add("PAYMENTTYPE", statusRequest.getPaymentType());

            // Set headers
            HttpHeaders headers = new HttpHeaders();
            headers.setContentType(MediaType.APPLICATION_FORM_URLENCODED);
            headers.setCacheControl(CacheControl.noCache());

            HttpEntity<MultiValueMap<String, String>> entity = new HttpEntity<>(formData, headers);

            ResponseEntity<String> response =
                restTemplate.exchange(url, HttpMethod.POST, entity, String.class);

            String responseBody = response.getBody();

            if ("FAILED".equalsIgnoreCase(responseBody)) {
                resultMap.put("STATUS", "FAILED");
                return resultMap;
            }

            // Parse XML response - disabled becuse not secured
            // DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();
            // DocumentBuilder builder = factory.newDocumentBuilder();
            // InputStream inputStream = new ByteArrayInputStream(responseBody.getBytes());
            // Document doc = builder.parse(inputStream);
            // doc.getDocumentElement().normalize();

            // NodeList nodes = doc.getDocumentElement().getChildNodes();

            //secure xml parsing
            DocumentBuilderFactory factory = DocumentBuilderFactory.newInstance();

            // Prevent XXE by disabling external entities
            factory.setFeature("http://apache.org/xml/features/disallow-doctype-decl", true);
            factory.setFeature("http://xml.org/sax/features/external-general-entities", false);
            factory.setFeature("http://xml.org/sax/features/external-parameter-entities", false);
            factory.setFeature("http://apache.org/xml/features/nonvalidating/load-external-dtd",
                false);
            factory.setXIncludeAware(false);
            factory.setExpandEntityReferences(false);

            // Proceed with parsing
            DocumentBuilder builder = factory.newDocumentBuilder();
            InputStream inputStream =
                new ByteArrayInputStream(responseBody.getBytes(StandardCharsets.UTF_8));
            Document doc = builder.parse(inputStream);
            doc.getDocumentElement().normalize();

            NodeList nodes = doc.getDocumentElement().getChildNodes();

            for (int i = 0; i < nodes.getLength(); i++) {
                Node node = nodes.item(i);
                if (node instanceof Element) {
                    resultMap.put(node.getNodeName(), node.getTextContent());
                }
            }

            resultMap.put("STATUS", "SUCCESS");
            return resultMap;

        } catch (Exception ex) {
            logger.error("Error during CheckStatus request: {}", ex.getMessage());
            resultMap.put("STATUS", "FAILED");
            return resultMap;
        }
    }

    private CheckStatusRequest prepareCheckStatusRequest(SuspectDto entity, String words) {
        CheckStatusRequest request = new CheckStatusRequest();

        request.setMallId(entity.getCaId());
        request.setChainMerchant("NA");
        request.setSessionId(entity.getSessionId());
        request.setTransIdMerchant(entity.getTransactionId());
        request.setWords(words);
        request.setPaymentChannel(entity.getPaymentChannel());
        request.setCurrency(360);
        request.setPurchaseCurrency(360);
        request.setPaymentType("");

        return request;
    }

    private String generateSha1(String input) {
        try {
            MessageDigest md = MessageDigest.getInstance("SHA-1");
            byte[] messageDigest = md.digest(input.getBytes(StandardCharsets.UTF_8));

            StringBuilder sb = new StringBuilder();
            for (byte b : messageDigest) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();
        } catch (NoSuchAlgorithmException e) {
            throw new RuntimeException("SHA-1 algorithm not available", e);
        }
    }

    private String getSharedKey(String institution, String bank) {
        List<PsSfVendorMstDto> psSfVendorMstDtoList = new ArrayList<>();

        String OPCS_BASE_URL = opcServiceProperties.getOpcsUrl();

        String url = String.format("/opcs/sysadm/vendormst/find-shared-key?institution=%s&bank=%s",
            institution, bank);

        psSfVendorMstDtoList =
            httpCallService.invokeOpcsService(OPCS_BASE_URL, url, HttpMethod.GET, null,
                new ParameterizedTypeReference<>() {
                });

        String sharedKey = "";

        if (psSfVendorMstDtoList != null) {
            if (!psSfVendorMstDtoList.isEmpty()) {
                PsSfVendorMstDto dto = psSfVendorMstDtoList.get(0);

                sharedKey = dto.getSharedKey();
            }
        }

        return sharedKey;
    }

    public void addPaymentQueue(DokuNotifyRequest message) {
        try {
            logger.info("Re-Sending message to RabbitMQ...");
            rabbitTemplate.convertAndSend(RabbitConfig.EXCHANGE_DOKU, RabbitConfig.DOKU_ROUTING_KEY,
                message);
            logger.info("Message sent successfully: " + message);
        } catch (Exception e) {
            System.err.println("Failed to send message: " + e.getMessage());
            e.printStackTrace();
        }
        logger.info("Re-Adding Doku To Queue");
    }
}
