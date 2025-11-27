package valid.uph.webapp.model.request;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Setter
@Getter
@Data
public class CaMasterFilterRequest {
    private String provider;
    private LocalDate beginEffectiveDate;
    private LocalDate endEffectiveDate;
}