package valid.uph.webapp.model.dto.projection;


import java.time.LocalDateTime;

public interface ReversalTransactionProjection {
    String getResponCode();
    String getTrxSeqNumber();
    LocalDateTime getReversalDate();
}
