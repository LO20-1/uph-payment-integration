package valid.uph.opcs.model.dto;

import java.math.BigDecimal;

/**
 * Projection for PsPaymentTbl entity.
 */
public interface PsPaymentTblPaymentDto {
    String getEmplid();
    String getRef1Descr();
    BigDecimal getPaymentAmt();
}
