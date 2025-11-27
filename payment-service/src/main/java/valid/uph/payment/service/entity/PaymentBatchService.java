package valid.uph.payment.service.entity;


import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.PaymentBatchTrx;
import valid.uph.payment.repository.PaymentBatchRepository;

@Service
@RequiredArgsConstructor
public class PaymentBatchService {

    private static final Logger logger = LoggerFactory.getLogger(PaymentBatchService.class);
    private final PaymentBatchRepository paymentBatchRepository;

    public List<PaymentBatchTrx> getUnpostedPaymentBatch(String studentId) {
        List<PaymentBatchTrx> paymentBatchList =
            paymentBatchRepository.getUnpostedPaymentBatch(studentId);

        return paymentBatchList;
    }
}
