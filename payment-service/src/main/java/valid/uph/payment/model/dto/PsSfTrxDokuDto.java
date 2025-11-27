package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsSfTrxDoku entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfTrxDokuDto {
    private String transactionId;
    private LocalDateTime effectiveDate;
    private Long effectiveSequence;
    private String words;
    private BigDecimal amount;
    private BigDecimal fromAmount;
    private BigDecimal amountDiff;
    private String institutionAcquirer;
    private String tenor;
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
