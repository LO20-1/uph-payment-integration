package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_CSX_EPAY_VW entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_CSX_EPAY_VW", schema = "SYSADM")
public class PsCsxEpayVw {

    @Id
    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplid;

    @Column(name = "CAMPUS_ID", length = 16)
    private String campusId;

    @Column(name = "ACCOUNT_NBR", nullable = false, length = 10)
    private String accountNbr;

    @Column(name = "ACCOUNT_BALANCE", nullable = false)
    private BigDecimal accountBalance;

    @Column(name = "ITEM_AMT")
    private BigDecimal itemAmt;

    @Column(name = "APPLIED_AMT")
    private BigDecimal appliedAmt;

    @Column(name = "DUE_DT")
    private LocalDate dueDt;

    @Column(name = "ITEM_TERM")
    private String itemTerm;
}
