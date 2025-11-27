package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for getting acad prog by emplid and acad prog.
 */
@Data
public class AcadProgActionRequest extends BaseRequest {

    @NotBlank
    private String emplid;

    @NotBlank
    private String acadProg;
}
