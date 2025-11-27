package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

@Data
public class CheckNimRequest extends BaseRequest {

    @NotBlank
    private String campusId;

    @NotBlank
    private String studentId;
}
