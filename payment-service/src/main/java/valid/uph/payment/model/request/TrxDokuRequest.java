package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for PS_U_SF_TRX_DOKU.
 */
@Data
public class TrxDokuRequest extends BaseRequest {

    @NotBlank
    private String transactionId;

    @NotBlank
    private LocalDateTime effectiveDate;

    @NotBlank
    private Long effectiveSequence;

    @NotBlank
    private String words;

    @NotBlank
    private BigDecimal amount;

    @NotBlank
    private BigDecimal fromAmount;

    @NotBlank
    private BigDecimal amountDiff;

    @NotBlank
    private String institutionAcquirer;

    @NotBlank
    private String tenor;

    @NotBlank
    private String promoId;

    private String statusLabel;

    private String responseCode;

    private String approvalCode;

    private String resultMessage;

    private Long paymentChannel;

    private String paymentCode;

    private String sessionId;

    private String bankName;

    private String creditCard;

    private LocalDateTime paymentDateTime;

    private String verifyId;

    private Long score;

    private String verifyStatus;

    private LocalDateTime datetimeCreated;
}
