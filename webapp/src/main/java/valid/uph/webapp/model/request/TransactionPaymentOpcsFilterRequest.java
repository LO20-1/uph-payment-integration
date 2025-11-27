package valid.uph.webapp.model.request;

import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class TransactionPaymentOpcsFilterRequest {
    private LocalDate tglAwal;
    private LocalDate tglAkhir;

    public TransactionPaymentOpcsFilterRequest(LocalDate tglAwal, LocalDate tglAkhir) {
        this.tglAwal = (tglAwal != null) ? tglAwal : LocalDate.now().minusYears(1);
        this.tglAkhir = (tglAkhir != null) ? tglAkhir : LocalDate.now();
    }
}
