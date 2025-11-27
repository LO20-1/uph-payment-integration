package valid.uph.payment.model;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
@Setter
@Builder
public class TempAwal {

    private String studentId;
    private String emplid;
    private String campusId;
    private String nama;
    private String jenjang;
    private String thnMasuk;
    private BigDecimal piutangSem;
    private BigDecimal piutangThn;
    private String kdPiut;
    private BigDecimal piutangAwalPerItem;
    private BigDecimal paymentPerItem;
    private BigDecimal piutangAmt;
    private LocalDateTime dueDate;
    private BigDecimal saldoPiutang;
    private String thnAkd;
    private Long semAkd;
    private String institution;
}
