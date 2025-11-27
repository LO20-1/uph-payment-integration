package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for create a new e-pay inquiry.
 */
@Data
public class EpayInquiryRequest extends BaseRequest {

    @NotBlank
    private String emplid;

    @NotBlank
    private String campusId;

    @NotBlank
    private String name;

    @NotBlank
    private String acadCareer;

    @NotBlank
    private String acadProg;

    @NotBlank
    private String acadYear;

    @NotBlank
    private String strm;

    @NotBlank
    private String acadYearCl;

    @NotBlank
    private String itemType;

    @NotBlank
    private String itemNbr;

    @NotBlank
    private String descr;

    @NotBlank
    private BigDecimal usffmaamt;

    private LocalDateTime dueDt;

    @NotBlank
    private String businessUnit;

    @NotBlank
    private LocalDateTime sccRowAddDttm;
}
