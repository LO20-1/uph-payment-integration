package valid.uph.payment.entity;

import java.io.Serializable;
import java.math.BigDecimal;
import lombok.Data;

/**
 * Composite key for CA_Master.
 */
@Data
public class CreditBalanceId implements Serializable {

    private String inquiryId;
    private String kdPiut;
    private BigDecimal saldoPiutang;
}
