package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for PsMsgCatDefine.
 */
@Data
public class MsgCatDefineRequest extends BaseRequest {

    @NotBlank
    private Long messageSetNbr;

    @NotBlank
    private Long messageNbr;

    @NotBlank
    private String messageText;

    @NotBlank
    private String msgSeverity;

    @NotBlank
    private LocalDateTime lastUpdateDttm;

    @NotBlank
    private String descrLong;
}
