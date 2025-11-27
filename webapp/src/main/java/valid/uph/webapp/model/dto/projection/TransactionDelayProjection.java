package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public interface TransactionDelayProjection {

    String getTrxSeqNumber();
    String getStudentId();
    LocalDate getPaymentDate();
    BigDecimal getTrxAmount();
    String getRcOriginal();
    Integer getRetryPosting();
    String getLastAction();
    Integer getLastActionId();
    String getLastRc();
    LocalDateTime getLastStartWs();
    LocalDateTime getLastEndWs();
}

