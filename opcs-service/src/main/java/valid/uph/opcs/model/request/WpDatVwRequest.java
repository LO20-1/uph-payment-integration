package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for PsSfWpDatVw.
 */
@Data
public class WpDatVwRequest extends BaseRequest {

    @NotBlank
    private String institution;

    @NotBlank
    private String acadCareer;

    @NotBlank
    private String emplid;

    @NotBlank
    private String name;

    @NotBlank
    private String campusId;

    @NotBlank
    private String acadProg;

    @NotBlank
    private String descr;
}
