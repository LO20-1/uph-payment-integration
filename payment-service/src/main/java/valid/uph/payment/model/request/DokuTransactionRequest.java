package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import lombok.Data;

/**
 * Request class for getting current doku transaction.
 */
@Data
public class DokuTransactionRequest extends BaseRequest {

    @NotBlank
    private String trxId;

    @NotBlank
    private String sessionId;

    @NotBlank
    private BigDecimal amount;

    @NotBlank
    private String effSeq;
}
