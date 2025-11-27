package valid.uph.payment.service.entity;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.InquiryTimeProjection;
import valid.uph.payment.entity.PaymentTrx;
import valid.uph.payment.repository.PaymentTrxRepository;

@Service
@RequiredArgsConstructor
public class PaymentTrxService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentTrxService.class);
    private final PaymentTrxRepository paymentTrxRepository;

    public List<PaymentTrx> findValidTransactions(String studentId) {
        List<PaymentTrx> paymentTrxList = paymentTrxRepository.findValidTransactions(studentId);

        return paymentTrxList;
    }

    public InquiryTimeProjection findLatestValidTransaction(String emplidParse) {
        InquiryTimeProjection inquiryTimeProjection =
            paymentTrxRepository.findLatestValidTransaction(emplidParse);
        return inquiryTimeProjection;
    }
}
