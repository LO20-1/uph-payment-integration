package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

public interface ReconsileResultProjection {
    String getStatus();
    String getTransactionRef();
    LocalDate getTransactionDate();
    String getTransactionTime();
    String getStudentId();
    BigDecimal getEpaymentAmount();
    BigDecimal getBankAmount();
    BigDecimal getSybAmount();
    LocalDateTime getValidationDate();
    String getReversal();
}
