package valid.uph.payment.service.impl;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest.ReversePaymentRequest;
import valid.uph.payment.model.request.DokuNotifyRequest;
import valid.uph.payment.model.request.InquiryRequest;
import valid.uph.payment.model.request.PaymentRequest;
import valid.uph.payment.model.response.BaseValueResponse;
import valid.uph.payment.service.EpaymentService;

/**
 * Epayment Service Implementation.
 */
@Service
@RequiredArgsConstructor
public class EpaymentServiceImpl implements EpaymentService {

    private final InquiryService inquiryService;
    private final PaymentService paymentService;
    private final DokuService dokuService;

    @Override
    public BaseValueResponse handleInquiry(InquiryRequest request) {
        return inquiryService.process(request);
    }

    @Override
    public BaseValueResponse processPayment(PaymentRequest request, String action) {
        return paymentService.process(request, action);
    }

    @Override
    public BaseValueResponse reversePayment(ReversePaymentRequest request) {
        // TODO Auto-generated method stub
        return paymentService.reversePayment(request);
    }

    @Override
    public BaseValueResponse handleDokuNotify(DokuNotifyRequest request)
        throws Exception {
        return dokuService.notify(request);
    }

    @Override
    public BaseValueResponse checkStatus() throws Exception {
        return dokuService.checkStatus();
    }


}
