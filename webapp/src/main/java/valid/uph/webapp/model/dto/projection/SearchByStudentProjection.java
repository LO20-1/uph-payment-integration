package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface SearchByStudentProjection {
    String getStudentId();
    String getTrxType();
    LocalDate getTrxDate();
    String getStatus();
    BigDecimal getTrxAmount();
    String getBank();
    String getDescription();
}
