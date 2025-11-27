package valid.uph.opcs.model.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Data Transfer Object for PsWpSuspect entity.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsWpSuspectDto {

    private Long logId;

    private String descr;

    private String institution;

    private String caId;

    private String emplid;

    private String transactionId;

    private String msgEventData;

    private String responseCode;

    private String url;

    private LocalDateTime dateTimeCreated;
}
