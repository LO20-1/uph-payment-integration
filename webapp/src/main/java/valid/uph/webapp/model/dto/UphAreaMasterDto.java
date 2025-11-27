package valid.uph.webapp.model.dto;

import lombok.*;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UphAreaMasterDto {
    private String areaCode;
    private String areaName;
    private LocalDateTime beginEffectiveDate;
    private LocalDateTime endEffectiveDate;
}
