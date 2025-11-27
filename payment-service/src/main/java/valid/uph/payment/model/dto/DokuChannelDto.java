package valid.uph.payment.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.payment.entity.DokuChannelProjection;

/**
 * DTO for PsSfCaId and PsSfVendorMst entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DokuChannelDto {

    private String channelId;

    private String sharedKey;

    public DokuChannelDto(DokuChannelProjection projection) {
        this.channelId = projection.getChannelid();
        this.sharedKey = projection.getSharedKey();
    }
}
