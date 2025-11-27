package valid.uph.webapp.model.request.tools;

import java.math.BigDecimal;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Reversal Request Class.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class ReversalRequest extends BaseRequest {

    private String studentId;
    private BigDecimal trxAmount;
    private BigDecimal admin;
    private String trxSeqNumber;
    private String tglReversal;
    private String jamReversal;
    private String caId;
    private String channelCode;
    private String pemanggil = "Provider";
}
