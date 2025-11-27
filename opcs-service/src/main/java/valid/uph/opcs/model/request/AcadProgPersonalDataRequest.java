package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for getting acad prog by current emplid.
 */
@Data
public class AcadProgPersonalDataRequest {

    @NotBlank
    private String currentEmplid;

    @NotBlank
    private String campusId;
}
