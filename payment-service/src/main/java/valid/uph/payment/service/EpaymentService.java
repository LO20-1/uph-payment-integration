package valid.uph.payment.service;

import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.ReversePaymentRequest;
import valid.uph.payment.model.request.DokuNotifyRequest;
import valid.uph.payment.model.request.InquiryRequest;
import valid.uph.payment.model.request.PaymentRequest;
import valid.uph.payment.model.response.BaseValueResponse;

/**
 * Epayment Service Interface.
 */
public interface EpaymentService {

    BaseValueResponse handleInquiry(InquiryRequest request);

    BaseValueResponse processPayment(PaymentRequest request, String action);

    BaseValueResponse reversePayment(ReversePaymentRequest request);

    BaseValueResponse handleDokuNotify(DokuNotifyRequest request) throws Exception;

    BaseValueResponse checkStatus() throws Exception;
}
