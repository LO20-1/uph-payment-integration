package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface PaymentDelayTransactionProjection {
    String getTrxSeqNumber();
    String getStudentId();
    LocalDateTime getPaymentDate();
    BigDecimal getTrxAmount();
    String getRcOriginal();
    String getLastAction();
    Long getLastActionId();
    String getLastRc();
    Integer getRetryPosting();
}

