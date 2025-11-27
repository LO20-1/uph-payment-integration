package valid.uph.payment.model.dto;


import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsSfWpPayChannelDto entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfWpPayChannelDto {

    private String institution;
    private String caId;
    private Long paymentChannel;
    private String channelId;
    private String description;
    private String activeFlag;
    private String siteUrl;
}
