package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface PaymentTransactionProjection {
    String getResponCode();
    String getTrxSeqNumber();
    String getCaId();
    String getChannelCode();
    String getStudentId();
    BigDecimal getTrxAmount();
    LocalDateTime getPaymentDate();
}
