package valid.uph.payment.model.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsSfWpReversalDto entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfWpReversalDto {
    private Long logId;
    private String caId;
    private String emplId;
    private String transactionId;
    private String responseCode;
    private String descr254;
    private LocalDateTime datetimeCreated;
}
