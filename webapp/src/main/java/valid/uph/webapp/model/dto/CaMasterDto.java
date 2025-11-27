package valid.uph.webapp.model.dto;

import lombok.*;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CaMasterDto {
    private String caId;
    private String shortName;
    private String fullName;
    private String providerId;
    private String rekeningBank;
    private LocalDateTime beginEffectiveDate;
    private LocalDateTime endEffectiveDate;
}