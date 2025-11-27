package valid.uph.payment.model.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsUNimHistory entity.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsNimHistoryDto {

    private String businessUnit;
    private String firstEmplid;
    private String uRunNbrId;
    private String prevEmplid;
    private String currentEmplid;
    private String campusId;
    private LocalDateTime lastUpdDttm;

}
