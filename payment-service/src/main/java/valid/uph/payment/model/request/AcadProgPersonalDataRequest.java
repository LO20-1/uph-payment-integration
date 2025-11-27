package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for getting acad prog by current emplid.
 */
@Data
public class AcadProgPersonalDataRequest extends BaseRequest {

    @NotBlank
    private String currentEmplid;

    @NotBlank
    private String campusId;
}