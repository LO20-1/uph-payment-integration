package valid.uph.payment.model.properties;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreditPaymentProperties {
    private String emplid;
    private String campusId;
    private String name;
    private String jenjang;
    private Long thnMasuk;
    private String piutangSem;
    private String piutangThn;
    private String kdPiut;
    private LocalDateTime dueDate;
    private String semAkd;
    private Long thnAkd;
    private String accountNbr;
    private String accountNbr1;
    private Long urutan;
    private BigDecimal itemAmt;
    private BigDecimal appliedAmt;
    private BigDecimal accountBalance;
    private BigDecimal dueAmt;
    private BigDecimal itemAmt1;
    private BigDecimal balancePerItem;
    private BigDecimal paymentPerItem;
    private BigDecimal piutangAmt;
    private BigDecimal saldoPiutang;
    private BigDecimal piutangAwalPerItem;
    private LocalDateTime sccRowAddDttm;
    private String itemNbr;
    private String itemType;
}
