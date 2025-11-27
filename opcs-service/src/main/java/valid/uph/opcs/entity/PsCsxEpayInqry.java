package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_CSX_EPAYINQUIRY entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_CSX_EPAYINQUIRY", schema = "SYSADM")
public class PsCsxEpayInqry {

    @Id
    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplid;

    @Column(name = "CAMPUS_ID", nullable = false, length = 16)
    private String campusId;

    @Column(name = "NAME", length = 61)
    private String name;

    @Column(name = "ACAD_CAREER", nullable = false, length = 4)
    private String acadCareer;

    @Column(name = "INTAKE_YEAR", length = 7)
    private String intakeYear;

    @Column(name = "ITEM_TERM", length = 4)
    private String itemTerm;

    @Column(name = "ACCOUNT_NBR", length = 10)
    private String accountNbr;

    @Column(name = "DUE_AMT")
    private BigDecimal dueAmt;

    @Column(name = "DUE_DT")
    private LocalDateTime dueDt;

    @Column(name = "BALANCE_AMT")
    private BigDecimal balanceAmt;

    @Column(name = "ACCOUNT_NBR_1", length = 10)
    private String accountNbr1;

    @Column(name = "ITEM_AMT_1")
    private BigDecimal itemAmt1;

    @Column(name = "CURRENT_TERM", length = 4)
    private String currentTerm;

    @Column(name = "CURRENT_YEAR", length = 7)
    private String currentYear;
}
