package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;


/**
 * Request class for PsSfWpPayChannel.
 */
@Data
public class WpPayChannelRequest extends BaseRequest {

    @NotBlank
    private String institution;

    @NotBlank
    private String caId;

    @NotBlank
    private Long paymentChannel;

    @NotBlank
    private String channelId;

    @NotBlank
    private String description;

    @NotBlank
    private String activeFlag;

    @NotBlank
    private String siteUrl;
}
