package valid.uph.payment.entity;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_PAYMENT_TBL entity class.
 */
@Getter
@Setter
public class PsPaymentTbl {
    private String emplid;
    private String ref1Descr;
    private BigDecimal paymentAmt;
}
