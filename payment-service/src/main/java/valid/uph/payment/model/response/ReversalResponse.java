package valid.uph.payment.model.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * A response class value for reversal.
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class ReversalResponse {

    private String responCode;

    private String responDescription;

    private String studentId;

    private String trxAmount;

    private String admin;

    private String mlpoRef;

    private String jamReversal;

    private String tglReversal;

    private String caId;

    private String channelCode;
}
