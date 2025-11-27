package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_ADM_APPL_PROG entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_ADM_APPL_PROG", schema = "SYSADM")
public class PsAdmApplProg {

    @Id
    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplid;

    @Column(name = "ACAD_CAREER", nullable = false, length = 4)
    private String acadCareer;

    @Column(name = "STDNT_CAR_NBR", nullable = false)
    private BigDecimal stdntCarNbr;

    @Column(name = "ADM_APPL_NBR", nullable = false, length = 8)
    private String admApplNbr;

    @Column(name = "APPL_PROG_NBR", nullable = false)
    private BigDecimal applProgNbr;

    @Column(name = "EFFDT", nullable = false)
    private LocalDate effdt;

    @Column(name = "EFFSEQ", nullable = false)
    private BigDecimal effseq;

    @Column(name = "INSTITUTION", nullable = false, length = 5)
    private String institution;

    @Column(name = "ACAD_PROG", nullable = false, length = 5)
    private String acadProg;

    @Column(name = "PROG_STATUS", nullable = false, length = 4)
    private String progStatus;

    @Column(name = "PROG_ACTION", nullable = false, length = 4)
    private String progAction;

    @Column(name = "ACTION_DT")
    private LocalDate actionDt;

    @Column(name = "PROG_REASON", nullable = false, length = 4)
    private String progReason;

    @Column(name = "ADMIT_TERM", nullable = false, length = 4)
    private String admitTerm;

    @Column(name = "EXP_GRAD_TERM", nullable = false, length = 4)
    private String expGradTerm;

    @Column(name = "REQ_TERM", nullable = false, length = 4)
    private String reqTerm;

    @Column(name = "ACAD_LOAD_APPR", nullable = false, length = 1)
    private String acadLoadAppr;

    @Column(name = "CAMPUS", nullable = false, length = 5)
    private String campus;

    @Column(name = "ACAD_PROG_DUAL", nullable = false, length = 5)
    private String acadProgDual;

    @Column(name = "JOINT_PROG_APPR", nullable = false, length = 1)
    private String jointProgAppr;

    @Column(name = "SSR_RS_CANDIT_NBR", nullable = false, length = 12)
    private String ssrRsCanditNbr;

    @Column(name = "SSR_APT_INSTANCE")
    private BigDecimal ssrAptInstance;

    @Column(name = "SSR_YR_OF_PROG", nullable = false, length = 4)
    private String ssrYrOfProg;

    @Column(name = "SSR_SHIFT", nullable = false, length = 12)
    private String ssrShift;

    @Column(name = "SSR_COHORT_ID", nullable = false, length = 12)
    private String ssrCohortId;

    @Column(name = "SCC_ROW_ADD_OPRID", nullable = false, length = 30)
    private String sccRowAddOprid;

    @Column(name = "SCC_ROW_ADD_DTTM")
    private LocalDateTime sccRowAddDttm;

    @Column(name = "SCC_ROW_UPD_OPRID", nullable = false, length = 30)
    private String sccRowUpdOprid;

    @Column(name = "SCC_ROW_UPD_DTTM")
    private LocalDateTime sccRowUpdDttm;
}
