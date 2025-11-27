package valid.uph.payment.service.entity;

import com.microsoft.sqlserver.jdbc.SQLServerException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.payment.entity.InquiryHeaderOcs2;
import valid.uph.payment.repository.InquiryHeaderOcs2Repository;

@Service
@RequiredArgsConstructor
public class InquiryHeaderOcs2Service {

    private static final Logger logger = LoggerFactory.getLogger(InquiryHeaderOcs2Service.class);
    private final InquiryHeaderOcs2Repository inquiryHeaderOcs2Repository;

    @Retryable(value = {
        SQLServerException.class}, maxAttempts = 5,
        backoff = @Backoff(delay = 300, maxDelay = 500, multiplier = 1.0))

    @Transactional
    public void saveHeaderOcs2(InquiryHeaderOcs2 source) {
        inquiryHeaderOcs2Repository.save(source);
    }
}
