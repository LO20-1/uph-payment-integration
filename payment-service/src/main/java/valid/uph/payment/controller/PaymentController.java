package valid.uph.payment.controller;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;
import valid.uph.payment.exception.ApplicationErrorCode;
import valid.uph.payment.exception.ErrorDetail;
import valid.uph.payment.exception.ErrorMessage;
import valid.uph.payment.model.properties.PaymentServiceProperties;
import valid.uph.payment.model.request.InquiryRequest;
import valid.uph.payment.model.request.PaymentRequest;
import valid.uph.payment.model.request.ReversalRequest;
import valid.uph.payment.model.response.BaseValueResponse;
import valid.uph.payment.model.response.InquiryResponse;
import valid.uph.payment.model.response.PaymentResponse;
import valid.uph.payment.model.response.ReversalResponse;

/**
 * Class for stress test only.
 */
@RestController
@RequestMapping("/test")
@RequiredArgsConstructor
public class PaymentController {
    private static final Logger logger = LoggerFactory.getLogger(PaymentController.class);

    private final PaymentServiceProperties properties;

    /**
     * API for inquiry.
     */
    @GetMapping("/inquiry")
    public ResponseEntity<BaseValueResponse<InquiryResponse>> inquiry(
        @RequestHeader("x-api-key") String apiKeyFromHeader, InquiryRequest request) {
        logger.info("API called for inquiry with apiKey: " + apiKeyFromHeader);

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        BaseValueResponse<InquiryResponse> response = createInquiryResponse();
        return ResponseEntity.ok(response);
    }

    /**
     * API for inquiry error.
     */
    @GetMapping("/inquiry-error")
    public ResponseEntity<BaseValueResponse<InquiryResponse>> inquiryError(
        @RequestHeader("x-api-key") String apiKeyFromHeader, InquiryRequest request) {
        logger.info("API called for inquiry with apiKey: " + apiKeyFromHeader);

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        BaseValueResponse<InquiryResponse> response = createInquiryErrorResponse(request);
        return ResponseEntity.ok(response);
    }

    private BaseValueResponse<InquiryResponse> createInquiryErrorResponse(InquiryRequest request) {
        BaseValueResponse<InquiryResponse> response = new BaseValueResponse<>();
        response.setSuccess(false);
        response.setMessage("Inquiry processing failed.");

        response.setValue(null);

        return response;
    }

    /**
     * API for payment.
     */
    @GetMapping("/payment")
    public ResponseEntity<BaseValueResponse<PaymentResponse>> payment(
        @RequestHeader("x-api-key") String apiKeyFromHeader, PaymentRequest request) {
        logger.info("API called for  with apiKey: " + apiKeyFromHeader);

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        BaseValueResponse<PaymentResponse> response = createPaymentResponse();
        return ResponseEntity.ok(response);
    }

    /**
     * API for payment error.
     */
    @GetMapping("/payment-error")
    public ResponseEntity<BaseValueResponse<PaymentResponse>> paymentError(
        @RequestHeader("x-api-key") String apiKeyFromHeader, PaymentRequest request) {
        logger.info("API called for payment with apiKey: " + apiKeyFromHeader);

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        BaseValueResponse<PaymentResponse> response = createPaymentErrorResponse(request);
        return ResponseEntity.ok(response);
    }

    /**
     * API for reversal.
     */
    @GetMapping("/reversal")
    public ResponseEntity<BaseValueResponse<ReversalResponse>> reversal(
        @RequestHeader("x-api-key") String apiKeyFromHeader, ReversalRequest request) {
        logger.info("API called for reversal with apiKey: " + apiKeyFromHeader);

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        BaseValueResponse<ReversalResponse> response = createReversalResponse();
        return ResponseEntity.ok(response);
    }

    /**
     * API for reversal error.
     */
    @GetMapping("/reversal-error")
    public ResponseEntity<BaseValueResponse<ReversalResponse>> reversalError(
        @RequestHeader("x-api-key") String apiKeyFromHeader, ReversalRequest request) {
        logger.info("API called for reversal with apiKey: " + apiKeyFromHeader);

        if (!properties.getApiKey().equals(apiKeyFromHeader)) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN).body(null);
        }

        BaseValueResponse<ReversalResponse> response = createReversalErrorResponse(request);
        return ResponseEntity.ok(response);
    }


    private BaseValueResponse<ReversalResponse> createReversalErrorResponse(
        ReversalRequest request) {
        BaseValueResponse<ReversalResponse> response = new BaseValueResponse<>();
        response.setSuccess(false);
        response.setMessage("Reversal processing failed.");

        response.setValue(null);

        return response;
    }

    private BaseValueResponse<PaymentResponse> createPaymentErrorResponse(PaymentRequest request) {
        BaseValueResponse<PaymentResponse> response = new BaseValueResponse<>();
        response.setSuccess(false);
        response.setMessage("Payment processing failed.");

        response.setValue(null);

        return response;
    }

    /**
     * Helper method to create a static InquiryResponse.
     */
    private BaseValueResponse<InquiryResponse> createInquiryResponse() {
        BaseValueResponse<InquiryResponse> response = new BaseValueResponse<>();
        response.setSuccess(true);
        response.setMessage("Inquiry processed successfully.");

        InquiryResponse inquiry = new InquiryResponse();
        inquiry.setResponCode("00");
        inquiry.setResponDescription("Successful");
        inquiry.setStudentId("01011180405");
        inquiry.setNama("IRFAN JELIN BATE'E");
        inquiry.setTrxAmount("17400000,00");
        inquiry.setCaId("0140012");
        inquiry.setChannelCode("5411");
        inquiry.setKetItemRow1("SPP");
        inquiry.setKetItemRow2("BPP POK+SKS");
        inquiry.setKetItemRow3("LAB/HER/DLL");
        inquiry.setKetItemRow4("eBook");
        inquiry.setKetItemRow5(null);
        inquiry.setItemRow1("0,00");
        inquiry.setItemRow2("16400000,00");
        inquiry.setItemRow3("0,00");
        inquiry.setItemRow4("0,00");
        inquiry.setItemRow5("0,00");
        inquiry.setDueDate(null);
        inquiry.setAreaCode("100");
        inquiry.setAreaName("UPH KARAWACI");

        response.setValue(inquiry);
//        response.setErrorMessage(null);

        return response;
    }

    /**
     * Helper method to create a static PaymentResponse.
     */
    private BaseValueResponse<PaymentResponse> createPaymentResponse() {
        BaseValueResponse<PaymentResponse> response = new BaseValueResponse<>();
        response.setSuccess(true);
        response.setMessage("Payment processed successfully.");

        PaymentResponse payment = new PaymentResponse();
        payment.setResponCode("00");
        payment.setResponDescription("Successful");
        payment.setStudentId("01011180405");
        payment.setNama("IRFAN JELIN BATE'E");
        payment.setTrxAmount("17400000,00");
        payment.setCaId("0140012");
        payment.setChannelCode("5411");
        payment.setMlpoRef("99903895001");
        payment.setAdmin("5000,00");
        payment.setTglBayar("20241212");
        payment.setJamBayar("151515");
        payment.setKetItemRow1("SPP");
        payment.setKetItemRow2("BPP POK+SKS");
        payment.setKetItemRow3("LAB/HER/DLL");
        payment.setKetItemRow4("EBK");
        payment.setKetItemRow5(null);
        payment.setItemRow1(BigDecimal.ZERO);
        payment.setItemRow2(BigDecimal.ZERO);
        payment.setItemRow3(BigDecimal.ZERO);
        payment.setItemRow4(BigDecimal.ZERO);
        payment.setItemRow5(BigDecimal.ZERO);
        payment.setDueDate(null);
        payment.setAreaCode("100");
        payment.setAreaName("UPH KARAWACI");

        response.setValue(payment);
//        response.setErrorMessage(null);


        return response;
    }

    /**
     * Helper method to create a static ReversalResponse.
     */
    private BaseValueResponse<ReversalResponse> createReversalResponse() {
        BaseValueResponse<ReversalResponse> response = new BaseValueResponse<>();
        response.setSuccess(true);
        response.setMessage("Reversal processed successfully.");

        ReversalResponse reversal = new ReversalResponse();
        reversal.setResponCode("49");
        reversal.setResponDescription("No record to reverse");
  
        response.setValue(reversal);
//        response.setErrorMessage(null);


        return response;
    }
}
