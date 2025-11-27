package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface InquiryTransactionProjection {
    String getResponCode();
    String getCaId();
    String getChannelCode();
    String getStudentId();
    BigDecimal getTrxAmount();
    LocalDateTime getInquiryDate();
}
