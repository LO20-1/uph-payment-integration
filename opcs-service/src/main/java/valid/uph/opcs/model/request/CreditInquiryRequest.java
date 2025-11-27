package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for getting inquiry by institution and emplid parse.
 */
@Data
public class CreditInquiryRequest extends BaseRequest {

    @NotBlank
    private String institution;

    @NotBlank
    private String emplidParse;
}
