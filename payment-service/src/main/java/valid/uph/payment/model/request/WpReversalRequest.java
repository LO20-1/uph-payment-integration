package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for PsSfWpReversal.
 */
@Data
public class WpReversalRequest extends BaseRequest {

    @NotBlank
    private Long logId;

    @NotBlank
    private String caId;

    @NotBlank
    private String emplId;

    @NotBlank
    private String transactionId;

    @NotBlank
    private String responseCode;

    @NotBlank
    private String descr254;

    @NotBlank
    private LocalDateTime datetimeCreated;
}
