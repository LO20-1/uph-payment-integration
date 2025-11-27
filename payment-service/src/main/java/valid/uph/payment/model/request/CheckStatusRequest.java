package valid.uph.payment.model.request;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Request class for checking DOKU transactions status.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class CheckStatusRequest extends BaseRequest {

    private String mallId;

    private String chainMerchant;

    private String sessionId;

    private String transIdMerchant;

    private String words;

    private String paymentChannel;

    private int currency;

    private int purchaseCurrency;

    private String paymentType;
}
