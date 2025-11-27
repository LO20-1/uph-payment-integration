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
 * PS_U_SF_EPAYINQRY entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_SF_EPAYINQRY", schema = "SYSADM")
public class PsSfEpayInqry {

    @Id
    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplid;

    @Column(name = "CAMPUS_ID", nullable = false, length = 16)
    private String campusId;

    @Column(name = "NAME", nullable = false, length = 50)
    private String name;

    @Column(name = "ACAD_CAREER", nullable = false, length = 4)
    private String acadCareer;

    @Column(name = "ACAD_PROG", nullable = false, length = 5)
    private String acadProg;

    @Column(name = "ACAD_YEAR", nullable = false, length = 4)
    private String acadYear;

    @Column(name = "STRM", nullable = false, length = 4)
    private String strm;

    @Column(name = "ACAD_YEAR_CL", nullable = false, length = 4)
    private String acadYearCl;

    @Column(name = "ITEM_TYPE", nullable = false, length = 12)
    private String itemType;

    @Column(name = "ITEM_NBR", nullable = false, length = 15)
    private String itemNbr;

    @Column(name = "DESCR", nullable = false, length = 30)
    private String descr;

    @Column(name = "U_SF_FA_AMT", nullable = false, precision = 16, scale = 2)
    private BigDecimal usffmaamt;

    @Column(name = "DUE_DT")
    private LocalDateTime dueDt;

    @Column(name = "BUSINESS_UNIT", nullable = false, length = 5)
    private String businessUnit;

    @Column(name = "SCC_ROW_ADD_DTTM")
    private LocalDateTime sccRowAddDttm;

//    @OneToMany(mappedBy = "psSfEpayInqry", fetch = FetchType.LAZY)
//    private List<PsAdmApplProg> admApplProg;
//
//    @ManyToOne
//    @JoinColumn(name = "PS_ITEM_TYPE_TBL", referencedColumnName = "ITEM_TYPE", insertable = false, updatable = false)
//    private PsItemTypeTbl itemTypeTbl;
}
