package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for PsSfWpMthddet.
 */
@Data
public class WpMthddetRequest extends BaseRequest {

    @NotBlank
    private String paymentMethodId;

    @NotBlank
    private LocalDateTime effectiveDate;

    @NotBlank
    private String effectiveStatus;

    @NotBlank
    private BigDecimal mdrRate;

    @NotBlank
    private BigDecimal sfFeeAmount;

    @NotBlank
    private LocalDateTime institutionActivationDate;

    @NotBlank
    private LocalDateTime institutionExpirationDate;

    @NotBlank
    private String chargeFeeAmount;

    @NotBlank
    private String bankIssuer;

    @NotBlank
    private String caId;

    @NotBlank
    private LocalDateTime lastUpdateDateTime;

    @NotBlank
    private String lastUpdateOperatorId;
}
