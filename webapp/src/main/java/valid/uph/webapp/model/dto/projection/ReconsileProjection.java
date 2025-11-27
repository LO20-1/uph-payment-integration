package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface ReconsileProjection {
    String getStudentId();
    String getTrxSeqNum();
    LocalDateTime getPaymentDate();
    BigDecimal getTrxAmount();
    String getStatus();
}
