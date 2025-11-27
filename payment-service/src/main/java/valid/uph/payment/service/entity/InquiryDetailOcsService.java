package valid.uph.payment.service.entity;

import com.microsoft.sqlserver.jdbc.SQLServerException;
import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.payment.entity.InquiryDetailOcs;
import valid.uph.payment.repository.InquiryDetailOcsRepository;

@Service
@RequiredArgsConstructor
public class InquiryDetailOcsService {

    private static final Logger logger = LoggerFactory.getLogger(InquiryDetailOcsService.class);
    private final InquiryDetailOcsRepository inquiryDetailOcsRepository;

    @Retryable(value = {
        SQLServerException.class}, maxAttempts = 5,
        backoff = @Backoff(delay = 300, maxDelay = 500, multiplier = 1.0))
    @Transactional
    public void saveInquiryDetailOcs(List<InquiryDetailOcs> target) {
        inquiryDetailOcsRepository.saveAll(target);
    }
}
