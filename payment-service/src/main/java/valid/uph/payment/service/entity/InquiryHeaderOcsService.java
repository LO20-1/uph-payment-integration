package valid.uph.payment.service.entity;

import com.microsoft.sqlserver.jdbc.SQLServerException;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.retry.annotation.Backoff;
import org.springframework.retry.annotation.Retryable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.payment.entity.InquiryHeaderOcs;
import valid.uph.payment.repository.InquiryHeaderOcsRepository;

@Service
@RequiredArgsConstructor
public class InquiryHeaderOcsService {

    private static final Logger logger = LoggerFactory.getLogger(InquiryHeaderOcsService.class);
    private final InquiryHeaderOcsRepository inquiryHeaderOcsRepository;

    public InquiryHeaderOcs findOngoing(String studentId, String formattedStartDate,
                                        String formattedEndDate) {
        InquiryHeaderOcs inquiryHeaderOcs =
            inquiryHeaderOcsRepository.findOngoing(studentId, formattedStartDate, formattedEndDate);

        return inquiryHeaderOcs;
    }

    @Retryable(value = {
        SQLServerException.class}, maxAttempts = 5,
        backoff = @Backoff(delay = 300, maxDelay = 500, multiplier = 1.0))
    @Transactional
    public InquiryHeaderOcs saveInquiryHeaderOcs(InquiryHeaderOcs source) {
        logger.info("Saving data for InquiryHeaderOcs");
        return inquiryHeaderOcsRepository.save(source);
    }
}
