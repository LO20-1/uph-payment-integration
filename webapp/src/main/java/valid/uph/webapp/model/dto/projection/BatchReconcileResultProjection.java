package valid.uph.webapp.model.dto.projection;

import java.time.LocalDate;

public interface BatchReconcileResultProjection {
    LocalDate getStartDate();
    LocalDate getEndDate();
    String getBankProvider();
    Integer getTrxEpayment();
    Integer getTrxMatch();
    LocalDate getLastUpdated();
    String getStatus();
}
