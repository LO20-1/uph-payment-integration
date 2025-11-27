package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;

public interface EpaymentTransactionGlProjection {
    String getCaId();
    String getBankDate();
    String getTglBayar();
    String getJamBayar();
    String getStudentId();
    String getTrxTypeId();
    String getEmplid();
    String getKdJur();
    BigDecimal getTrxAmount();
    BigDecimal getOpcsPaymentAmt();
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
    BigDecimal getFee();
    BigDecimal getEbk();
    BigDecimal getOther();
    BigDecimal getJumlah();
}