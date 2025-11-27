package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import lombok.Data;

/**
 * Request class for updating PsCsxEpayInqry.
 */
@Data
public class CsxEpayInqryRequest extends BaseRequest {
    @NotBlank
    private String emplid;

    @NotBlank
    private String campusId;

    @NotBlank
    private String name;

    @NotBlank
    private String acadCareer;

    @NotBlank
    private String intakeYear;

    @NotBlank
    private String itemTerm;

    @NotBlank
    private String accountNbr;

    @NotBlank
    private Long dueAmt;

    @NotBlank
    private LocalDate dueDt;

    @NotBlank
    private Long balanceAmt;

    @NotBlank
    private String accountNbr1;

    @NotBlank
    private Long itemAmt1;

    @NotBlank
    private String currentTerm;

    @NotBlank
    private String currentYear;
}
