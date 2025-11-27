package valid.uph.webapp.model.dto.projection;

import java.math.BigDecimal;

public interface TransactionPaymentOpcsSummaryProjection {

    String getInstitution();
    String getBankAcc();
    BigDecimal getPaymentAmt();
    BigDecimal getRefund();
    BigDecimal getNetPayment();
    BigDecimal getJumlah();
    BigDecimal getSelisih();
    BigDecimal getSpp();
    BigDecimal getSsf();
    BigDecimal getBpp();
    BigDecimal getTui();
    BigDecimal getSks();
    BigDecimal getSto();
    BigDecimal getLab();
    BigDecimal getJas();
    BigDecimal getHer();
    BigDecimal getLaf();
    BigDecimal getAdm();
    BigDecimal getDenda();
    BigDecimal getPindah();
    BigDecimal getSidang();
    BigDecimal getWisuda();
    BigDecimal getOthIncome();
    BigDecimal getExcess();
}
