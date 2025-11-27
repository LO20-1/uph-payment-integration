package valid.uph.payment.service.entity;

import com.microsoft.sqlserver.jdbc.SQLServerException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.payment.entity.InquiryTrx;
import valid.uph.payment.repository.InquiryTrxRepository;

@Service
@RequiredArgsConstructor
public class InquiryTrxService {

    private static final Logger logger = LoggerFactory.getLogger(InquiryTrxService.class);
    private final InquiryTrxRepository inquiryTrxRepository;

    @Retryable(value = {
        SQLServerException.class}, maxAttempts = 5,
        backoff = @Backoff(delay = 300, maxDelay = 500, multiplier = 1.0))
    @Transactional
    public void saveInquiryTrx(InquiryTrx source) {
        inquiryTrxRepository.save(source);
    }
}
