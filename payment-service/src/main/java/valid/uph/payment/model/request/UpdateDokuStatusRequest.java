package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Request class for updating DOKU transactions status.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class UpdateDokuStatusRequest extends BaseRequest {

    @NotBlank
    private String approvalCode;

    @NotBlank
    private String paymentCode;

    @NotBlank
    private String bankNm;

    @NotBlank
    private LocalDateTime paymentDateTime;

    @NotBlank
    private String transactionId;
}