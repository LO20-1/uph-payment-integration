package valid.uph.payment.model.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PS_U_SF_WEBPAY_LOG entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsWebPayLogDto {
    private Long logId;
    private String caId;
    private String emplid;
    private String transactionId;
    private String msgEventData;
    private String responseCode;
    private String url;
    private LocalDateTime datetimeCreated;
}
