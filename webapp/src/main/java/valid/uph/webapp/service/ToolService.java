package valid.uph.webapp.service;
 
import valid.uph.webapp.model.BaseValueResponse;
import valid.uph.webapp.model.request.tools.InquiryRequest;
import valid.uph.webapp.model.request.tools.PaymentRequest;
import valid.uph.webapp.model.request.tools.ReversalRequest;

public interface ToolService {
    BaseValueResponse handleInquiry(InquiryRequest request);
    BaseValueResponse processPayment(PaymentRequest request);
    BaseValueResponse reversePayment(ReversalRequest request);
}


