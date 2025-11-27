package valid.uph.webapp.model.request;

import java.time.LocalDate;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
public class StatusTransactionFilterRequest {
    private LocalDate tglAwal;
    private LocalDate tglAkhir;
    private String jenisStatusTransaction;

    public StatusTransactionFilterRequest(LocalDate tglAwal, LocalDate tglAkhir, String status) {
        this.tglAwal = (tglAwal != null) ? tglAwal : LocalDate.now().minusYears(1);
        this.tglAkhir = (tglAkhir != null) ? tglAkhir : LocalDate.now();
        this.jenisStatusTransaction = (status != null) ? status : "Payment Sukses"; 
    }
}
