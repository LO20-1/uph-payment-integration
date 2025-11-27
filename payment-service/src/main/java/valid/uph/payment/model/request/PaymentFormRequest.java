package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for updating wm form sequence for payment flow.
 */
@Data
public class PaymentFormRequest extends BaseRequest {

    @NotBlank
    private Long lastCtrNumber;

    private LocalDateTime lastCtrRstDt;
}
