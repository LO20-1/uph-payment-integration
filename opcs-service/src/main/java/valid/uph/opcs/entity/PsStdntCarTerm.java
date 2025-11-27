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
 * PS_STDNT_CAR_TERM entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_STDNT_CAR_TERM", schema = "SYSADM")
public class PsStdntCarTerm {

    @Id
    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplid;

    @Column(name = "ACAD_CAREER", length = 6)
    private String acadCareer;

    @Column(name = "INSTITUTION", length = 4)
    private String institution;

    @Column(name = "STRM", length = 6)
    private String strm;

    @Column(name = "REG_CARD_DATE")
    private LocalDateTime regCardDate;

    @Column(name = "WITHDRAW_CODE", length = 4)
    private String withdrawCode;

    @Column(name = "WITHDRAW_REASON", length = 10)
    private String withdrawReason;

    @Column(name = "WITHDRAW_DATE")
    private LocalDateTime withdrawDate;

    @Column(name = "LAST_DATE_ATTENDED")
    private LocalDateTime lastDateAttended;

    @Column(name = "STDNT_CAR_NBR")
    private BigDecimal stdntCarNbr;

    @Column(name = "ACAD_PROG_PRIMARY", length = 6)
    private String acadProgPrimary;

    @Column(name = "ACAD_LOAD_APPR", length = 1)
    private String acadLoadAppr;

    @Column(name = "ACADEMIC_LOAD", length = 3)
    private String academicLoad;

    @Column(name = "FA_LOAD", length = 1)
    private String faLoad;

    @Column(name = "ACAD_LEVEL_PROJ", length = 4)
    private String acadLevelProj;

    @Column(name = "ACAD_LEVEL_BOT", length = 4)
    private String acadLevelBot;

    @Column(name = "ACAD_LEVEL_EOT", length = 4)
    private String acadLevelEot;

    @Column(name = "NSLDS_LOAN_YEAR", length = 4)
    private String nsldsLoanYear;

    @Column(name = "OVRD_ACAD_LVL_PROJ", length = 4)
    private String ovrdAcadLvlProj;

    @Column(name = "OVRD_ACAD_LVL_ALL", length = 4)
    private String ovrdAcadLvlAll;

    @Column(name = "ELIG_TO_ENROLL", length = 1)
    private String eligToEnroll;

    @Column(name = "OVRD_MAX_UNITS", length = 1)
    private String ovrdMaxUnits;

    @Column(name = "MAX_TOTAL_UNIT")
    private BigDecimal maxTotalUnit;

    @Column(name = "MAX_NOGPA_UNIT")
    private BigDecimal maxNogpaUnit;

    @Column(name = "MAX_AUDIT_UNIT")
    private BigDecimal maxAuditUnit;

    @Column(name = "MAX_WAIT_UNIT")
    private BigDecimal maxWaitUnit;

    @Column(name = "MIN_TOTAL_UNIT")
    private BigDecimal minTotalUnit;

    @Column(name = "OVRD_BILL_UNITS", length = 1)
    private String ovrdBillUnits;

    @Column(name = "PROJ_BILL_UNT")
    private BigDecimal projBillUnt;

    @Column(name = "UNT_TAKEN_PRGRSS")
    private BigDecimal untTakenPrgrss;

    @Column(name = "UNT_PASSD_PRGRSS")
    private BigDecimal untPassdPrgrss;

    @Column(name = "UNT_TAKEN_GPA")
    private BigDecimal untTakenGpa;

    @Column(name = "UNT_PASSD_GPA")
    private BigDecimal untPassdGpa;

    @Column(name = "UNT_TAKEN_NOGPA")
    private BigDecimal untTakenNogpa;

    @Column(name = "UNT_PASSD_NOGPA")
    private BigDecimal untPassdNogpa;

    @Column(name = "UNT_INPROG_GPA")
    private BigDecimal untInprogGpa;

    @Column(name = "UNT_INPROG_NOGPA")
    private BigDecimal untInprogNogpa;

    @Column(name = "GRADE_POINTS")
    private BigDecimal gradePoints;

    @Column(name = "UNT_AUDIT")
    private BigDecimal untAudit;

    @Column(name = "UNT_TRNSFR")
    private BigDecimal untTrnsfr;

    @Column(name = "TRF_TAKEN_GPA")
    private BigDecimal trfTakenGpa;

    @Column(name = "TRF_TAKEN_NOGPA")
    private BigDecimal trfTakenNogpa;

    @Column(name = "TRF_PASSED_GPA")
    private BigDecimal trfPassedGpa;

    @Column(name = "TRF_PASSED_NOGPA")
    private BigDecimal trfPassedNogpa;

    @Column(name = "TRF_GRADE_POINTS")
    private BigDecimal trfGradePoints;

    @Column(name = "UNT_TEST_CREDIT")
    private BigDecimal untTestCredit;

    @Column(name = "UNT_OTHER")
    private BigDecimal untOther;

    @Column(name = "UNT_TAKEN_FA")
    private BigDecimal untTakenFa;

    @Column(name = "UNT_PASSD_FA")
    private BigDecimal untPassdFa;

    @Column(name = "UNT_TAKEN_FA_GPA")
    private BigDecimal untTakenFaGpa;

    @Column(name = "GRADE_POINTS_FA")
    private BigDecimal gradePointsFa;

    @Column(name = "UNT_TERM_TOT")
    private BigDecimal untTermTot;

    @Column(name = "RESET_CUM_STATS", length = 1)
    private String resetCumStats;

    @Column(name = "TOT_TAKEN_PRGRSS")
    private BigDecimal totTakenPrgrss;

    @Column(name = "TOT_PASSD_PRGRSS")
    private BigDecimal totPassdPrgrss;

    @Column(name = "TOT_TAKEN_GPA")
    private BigDecimal totTakenGpa;

    @Column(name = "TOT_PASSD_GPA")
    private BigDecimal totPassdGpa;

    @Column(name = "TOT_TAKEN_NOGPA")
    private BigDecimal totTakenNogpa;

    @Column(name = "TOT_PASSD_NOGPA")
    private BigDecimal totPassdNogpa;

    @Column(name = "TOT_INPROG_GPA")
    private BigDecimal totInprogGpa;

    @Column(name = "TOT_INPROG_NOGPA")
    private BigDecimal totInprogNogpa;

    @Column(name = "TOT_AUDIT")
    private BigDecimal totAudit;

    @Column(name = "TOT_TRNSFR")
    private BigDecimal totTrnsfr;

    @Column(name = "TOT_TEST_CREDIT")
    private BigDecimal totTestCredit;

    @Column(name = "TOT_OTHER")
    private BigDecimal totOther;

    @Column(name = "TOT_CUMULATIVE")
    private BigDecimal totCumulative;

    @Column(name = "TOT_GRADE_POINTS")
    private BigDecimal totGradePoints;

    @Column(name = "TOT_TAKEN_FA")
    private BigDecimal totTakenFa;

    @Column(name = "TOT_PASSD_FA")
    private BigDecimal totPassdFa;

    @Column(name = "TOT_TAKEN_FA_GPA")
    private BigDecimal totTakenFaGpa;

    @Column(name = "TOT_GRD_POINTS_FA")
    private BigDecimal totGrdPointsFa;

    @Column(name = "FORM_OF_STUDY", length = 3)
    private String formOfStudy;

    @Column(name = "TERM_TYPE", length = 3)
    private String termType;

    @Column(name = "CLASS_RANK_NBR")
    private BigDecimal classRankNbr;

    @Column(name = "CLASS_RANK_TOT")
    private BigDecimal classRankTot;

    @Column(name = "SEL_GROUP", length = 4)
    private String selGroup;

    @Column(name = "TUIT_CALC_REQ", length = 1)
    private String tuitCalcReq;

    @Column(name = "TUIT_CALC_DTTM")
    private LocalDateTime tuitCalcDttm;

    @Column(name = "FA_STATS_CALC_REQ", length = 1)
    private String faStatsCalcReq;

    @Column(name = "FA_STATS_CALC_DTTM")
    private LocalDateTime faStatsCalcDttm;

    @Column(name = "FA_ELIGIBILITY", length = 1)
    private String faEligibility;

    @Column(name = "BILLING_CAREER", length = 4)
    private String billingCareer;

    @Column(name = "UNIT_MULTIPLIER")
    private BigDecimal unitMultiplier;

    @Column(name = "ACAD_YEAR", length = 4)
    private String acadYear;

    @Column(name = "ACAD_GROUP_ADVIS", length = 4)
    private String acadGroupAdvis;

    @Column(name = "CUR_RESIDENT_TERMS")
    private BigDecimal curResidentTerms;

    @Column(name = "TRF_RESIDENT_TERMS")
    private BigDecimal trfResidentTerms;

    @Column(name = "CUM_RESIDENT_TERMS")
    private BigDecimal cumResidentTerms;

    @Column(name = "ACAD_PLAN", length = 10)
    private String acadPlan;

    @Column(name = "ACAD_PLAN_NAME", length = 35)
    private String acadPlanName;

    @Column(name = "TRANSMIT_DATE")
    private LocalDateTime transmitDate;

    @Column(name = "TRANSMIT_STATUS", length = 1)
    private String transmitStatus;

    @Column(name = "FISCAL_YEAR", length = 4)
    private String fiscalYear;

    @Column(name = "LAST_UPDT_DTTM")
    private LocalDateTime lastUpdtDttm;

    @Column(name = "USER_ID", length = 30)
    private String userId;

    @Column(name = "UPDATE_REASON", length = 20)
    private String updateReason;

    @Column(name = "UPDATE_TYPE", length = 4)
    private String updateType;

    @Column(name = "TERMINAL_COURSE", length = 3)
    private String terminalCourse;
}
