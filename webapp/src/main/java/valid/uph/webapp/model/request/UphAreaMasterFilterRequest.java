package valid.uph.webapp.model.request;

import java.time.LocalDate;

import lombok.*;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UphAreaMasterFilterRequest {
    private LocalDate beginEffectiveDate;
    private LocalDate endEffectiveDate;
}

