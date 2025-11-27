package valid.uph.webapp.model.request;

import java.time.LocalDate;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class UploadedReconsileRequest {
    private String batchStatus;
    private String bankProvider;
    private LocalDate startDate;
    private LocalDate endDate;
}
