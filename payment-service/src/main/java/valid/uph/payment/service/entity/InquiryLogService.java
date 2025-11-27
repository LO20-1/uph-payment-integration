package valid.uph.payment.service.entity;

import com.microsoft.sqlserver.jdbc.SQLServerException;
import java.time.LocalDateTime;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.payment.entity.InquiryLog;
import valid.uph.payment.repository.InquiryLogRepository;

@Service
@RequiredArgsConstructor
public class InquiryLogService {

    private static final Logger logger = LoggerFactory.getLogger(InquiryLogService.class);
    private final InquiryLogRepository inquiryLogRepository;

    @Retryable(value = {
        SQLServerException.class}, maxAttempts = 5,
        backoff = @Backoff(delay = 300, maxDelay = 500, multiplier = 1.0))
    @Transactional
    public void updateInquiryLogToNull(String studentId, String inquiryId,
                                       String eventName) {
        inquiryLogRepository.clearOngoingInquiryLogs(studentId, inquiryId, eventName);
    }

    @Retryable(value = {
        SQLServerException.class}, maxAttempts = 5,
        backoff = @Backoff(delay = 300, maxDelay = 500, multiplier = 1.0))
    @Transactional
    public void insertOutgoingInquiryLog(String studentId, String inquiryId, String eventName,
                                         LocalDateTime inquiryDate) {
        inquiryLogRepository.insertOutgoingInquiryLog(studentId, inquiryId, eventName, inquiryDate);
    }

    @Retryable(value = {
        SQLServerException.class}, maxAttempts = 5,
        backoff = @Backoff(delay = 300, maxDelay = 500, multiplier = 1.0))
    @Transactional
    public void saveInquiryLog(InquiryLog source) {
        inquiryLogRepository.save(source);
    }
}
