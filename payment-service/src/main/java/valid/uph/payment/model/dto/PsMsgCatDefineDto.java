package valid.uph.payment.model.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PSMSGCATDEFN entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsMsgCatDefineDto {
    private Long messageSetNbr;
    private Long messageNbr;
    private String messageText;
    private String msgSeverity;
    private LocalDateTime lastUpdateDttm;
    private String descrLong;
}
