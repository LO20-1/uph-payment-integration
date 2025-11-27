package valid.uph.webapp.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.webapp.model.record.RecapBankRecord;

@Setter
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class RecapSummaryBank {
    private LocalDate tanggal;
    private Long totalTransaksi;
    private BigDecimal jumlah;
    private BigDecimal komisi;
    private List<RecapBankRecord> records = new ArrayList<>();
}