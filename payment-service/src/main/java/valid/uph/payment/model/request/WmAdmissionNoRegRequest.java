package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for getting wm admission.
 */
@Data
public class WmAdmissionNoRegRequest extends BaseRequest {

    @NotBlank(message = "No reg is required.")
    private String noReg;

    @NotBlank(message = "Student id is required.")
    private String studentId;
}

