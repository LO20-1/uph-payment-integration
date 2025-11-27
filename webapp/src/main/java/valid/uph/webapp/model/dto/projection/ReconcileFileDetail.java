package valid.uph.webapp.model.dto.projection;

import java.time.LocalDate;

public interface ReconcileFileDetail {
    LocalDate getRecapDate();
    String getFileName();
    LocalDate getStartDate();
    LocalDate getEndDate();
    int getTransactionFound();
    int getTransactionCount();
}
