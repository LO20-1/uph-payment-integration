package valid.uph.payment.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsSfVendorMst entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfVendorMstDto {

    private String institution;
    private String caId;
    private String name;
    private String sharedKey;
    private String scriptName;
    private String activeFlag;
}
