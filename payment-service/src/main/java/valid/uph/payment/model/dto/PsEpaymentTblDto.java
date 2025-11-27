package valid.uph.payment.model.dto;

import java.math.BigDecimal;
/**
 * PsItemTypeTbl DTO class for transferring PsItemTypeTbl data.
 */
public interface PsEpaymentTblDto {
    String getEmplid();
    String getRef1Descr();
    BigDecimal getPaymentAmt();
}
