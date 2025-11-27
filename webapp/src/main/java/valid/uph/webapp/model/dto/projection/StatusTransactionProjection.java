package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface StatusTransactionProjection {
    String getStudentId();
    String getStatus();
    String getBank();
    LocalDate getTrxDate();
    BigDecimal getTrxAmount();
    String getTrxNumber();
}