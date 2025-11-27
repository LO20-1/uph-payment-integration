package valid.uph.opcs.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsSfCaId entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfCaIdDto {
    private String institution;
    private String caId;
    private String bankName;
    private String description;
    private String channelId;
}
