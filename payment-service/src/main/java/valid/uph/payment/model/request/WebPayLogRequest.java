package valid.uph.payment.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for PsSfWebPayLog.
 */
@Data
public class WebPayLogRequest extends BaseRequest {

    @NotBlank
    private String caId;

    @NotBlank
    private String emplid;

    @NotBlank
    private String transactionId;

    @NotBlank
    private String msgEventData;

    @NotBlank
    private String responseCode;

    @NotBlank
    private String url;

    @NotBlank
    private LocalDateTime datetimeCreated;
}
