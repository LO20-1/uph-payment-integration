package valid.uph.webapp.model.request;

import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class TransactionPaymentOpcsSummaryFilterRequest {
    private LocalDate tglAwal;
    private LocalDate tglAkhir;
    private String bu;

    public TransactionPaymentOpcsSummaryFilterRequest(LocalDate tglAwal, LocalDate tglAkhir, String bu) {
        this.tglAwal = (tglAwal != null) ? tglAwal : LocalDate.now().minusYears(1);
        this.tglAkhir = (tglAkhir != null) ? tglAkhir : LocalDate.now();
        this.bu = (bu != null) ? bu : "UPH"; 
    }
}
