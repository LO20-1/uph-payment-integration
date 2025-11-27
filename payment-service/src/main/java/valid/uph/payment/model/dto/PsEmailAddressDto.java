package valid.uph.payment.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsEmailAddressDto entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsEmailAddressDto {
    private String emplid;
    private String eAddrType;
    private String emailAddr;
    private String prefEmailFlag;
}
