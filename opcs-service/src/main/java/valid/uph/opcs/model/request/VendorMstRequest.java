package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for VendorMst.
 */
@Data
public class VendorMstRequest extends BaseRequest {

    @NotBlank
    private String institution;

    @NotBlank
    private String caId;

    @NotBlank
    private String name;

    @NotBlank
    private String sharedKey;

    @NotBlank
    private String scriptName;

    @NotBlank
    private String activeFlag;
}
