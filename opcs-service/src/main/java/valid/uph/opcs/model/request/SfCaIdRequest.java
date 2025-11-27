package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for PS_U_SF_CA_ID.
 */
@Data
public class SfCaIdRequest extends BaseRequest {

    @NotBlank
    private String institution;

    @NotBlank
    private String caId;

    @NotBlank
    private String bankName;

    @NotBlank
    private String description;

    @NotBlank
    private String channelId;
}
