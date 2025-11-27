package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for PsWpSuspect.
 */
@Data
public class WpSuspectRequest extends BaseRequest {

    @NotBlank
    private Long logId;

    @NotBlank
    private String descr;

    @NotBlank
    private String institution;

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
    private LocalDateTime dateTimeCreated;
}
