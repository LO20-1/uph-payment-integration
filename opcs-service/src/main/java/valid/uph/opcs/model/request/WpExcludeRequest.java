package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for creating a PsUSfWpExclude entity.
 */
@Data
public class WpExcludeRequest extends BaseRequest {

    @NotBlank(message = "EMPLID is required.")
    private String emplid;

    private LocalDateTime sccRowAddDttm;

}
