package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for validating emplid at PsUSfWpExclude entity.
 */
@Data
public class ValidateExcludeRequest extends BaseRequest {

    @NotBlank(message = "Emplid is required.")
    private String emplid;

    @NotBlank(message = "Student Id is required.")
    private String studentId;

    @NotBlank(message = "Current Emplid is required.")
    private String currentEmplid;
}