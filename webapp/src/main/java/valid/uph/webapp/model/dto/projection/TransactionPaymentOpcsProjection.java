package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;
import java.time.LocalDate;

public interface TransactionPaymentOpcsProjection {
    String getCaId();
    LocalDate getPaymentDate();
    String getStudentId();
    String getEmplid();
    String getKdJur();
    String getJurusan();
    String getAdmitTerm();
    BigDecimal getTrxAmount();
    BigDecimal getSpp();
    BigDecimal getBpp();
    BigDecimal getSks();
    BigDecimal getFsl();
    BigDecimal getCcl();
    BigDecimal getHer();
    BigDecimal getSeragam();
    BigDecimal getJas();
    BigDecimal getLab();
    BigDecimal getMis();
    BigDecimal getTby();
    BigDecimal getLbh();
    BigDecimal getOther();
    BigDecimal getJumlah();
}

