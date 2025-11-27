package valid.uph.webapp.model.request;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class ReconsileResultsRequest {
    private String status;
    private String bankProvider;
    private LocalDate trxDate;
    private LocalDate validationDate;
    private LocalDate startDate;
    private LocalDate endDate;
}
