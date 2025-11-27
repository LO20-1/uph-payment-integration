package valid.uph.webapp.model.request;

import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class EpaymentTransactionFilterRequest {
    private LocalDate tglAwal;
    private LocalDate tglAkhir;
    private String caId;

    public EpaymentTransactionFilterRequest(LocalDate tglAwal, LocalDate tglAkhir, String caId) {
        this.tglAwal = (tglAwal != null) ? tglAwal : LocalDate.now().minusMonths(3);
        this.tglAkhir = (tglAkhir != null) ? tglAkhir : LocalDate.now();
        this.caId = (caId != null && !caId.isEmpty()) ? caId : "000014";
    }
}
