package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for updating wm admission payment flow.
 */
@Data
public class AdmissionPaymentRequest extends BaseRequest {

    @NotBlank
    private String noForm;

    @NotBlank
    private BigDecimal amount;

    @NotBlank
    private Long block;

    @NotBlank
    private Long payment;

    @NotBlank
    private LocalDateTime paymentDate;

    @NotBlank
    private String transactionNo;
}
