package valid.uph.webapp.model.request;

import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.Setter;

@Data
@AllArgsConstructor
@Setter
@Getter
public class MatrixCaAreaProgFilterRequest {
    private String field;
    private LocalDate beginEffectiveDate;
    private LocalDate endEffectiveDate;
}
