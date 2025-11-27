package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for getting current doku transaction.
 */
@Data
public class EpayDetRequest extends BaseRequest {

    @NotBlank
    private String businessUnit;

    @NotBlank
    private String emplid;

    @NotBlank
    private String campusId;

    @NotBlank
    private String itemType;

    @NotBlank
    private String descr;

    @NotBlank
    private BigDecimal usfFaAmt;

    @NotBlank
    private LocalDateTime dueDate;
}
