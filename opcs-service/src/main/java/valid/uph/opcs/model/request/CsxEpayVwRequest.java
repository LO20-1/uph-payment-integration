package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Data;

/**
 * Request class for updating PsCsxEpayVw.
 */
@Data
public class CsxEpayVwRequest extends BaseRequest {

    @NotBlank
    private String emplid;

    @NotBlank
    private String campusId;

    @NotBlank
    private String accountNbr;

    @NotBlank
    private BigDecimal accountBalance;

    @NotBlank
    private BigDecimal itemAmt;

    @NotBlank
    private BigDecimal appliedAmt;

    @NotBlank
    private LocalDate dueDt;

    @NotBlank
    private String itemTerm;
}
