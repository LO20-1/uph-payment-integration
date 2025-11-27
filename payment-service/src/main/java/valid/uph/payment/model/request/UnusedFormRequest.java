package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for deleting wm sequence failed payment flow.
 */
@Data
public class UnusedFormRequest extends BaseRequest {

    @NotBlank
    private Long formUnusedId;

    @NotBlank
    private Long formUnused;
}
