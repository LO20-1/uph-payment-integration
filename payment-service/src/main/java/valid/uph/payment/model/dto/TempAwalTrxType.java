package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class TempAwalTrxType {
    private String trxTypeId;
    private String nama;
    private String thnMasuk;
    private String thnAkd;
    private String semAkd;
    private LocalDateTime dueDate;
    private BigDecimal saldoPiutang;
}