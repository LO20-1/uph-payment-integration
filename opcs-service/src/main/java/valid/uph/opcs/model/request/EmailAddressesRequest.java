package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for getting current doku transaction.
 */
@Data
public class EmailAddressesRequest extends BaseRequest {

    @NotBlank
    private String emplid;

    @NotBlank
    private String eAddrType;

    @NotBlank
    private String emailAddr;

    @NotBlank
    private String prefEmailFlag;
}
