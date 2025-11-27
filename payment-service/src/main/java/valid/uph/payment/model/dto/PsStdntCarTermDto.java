package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO class for PS_STDNT_CAR_TERM.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsStdntCarTermDto {

    private String emplid;
    private String acadCareer;
    private String institution;
    private String strm;
    private LocalDateTime regCardDate;
    private String withdrawCode;
    private String withdrawReason;
    private LocalDateTime withdrawDate;
    private LocalDateTime lastDateAttended;
    private BigDecimal stdntCarNbr;
    private String acadProgPrimary;
    private String acadLoadAppr;
    private String academicLoad;
    private String faLoad;
    private String acadLevelProj;
    private String acadLevelBot;
    private String acadLevelEot;
    private String nsldsLoanYear;
    private String ovrdAcadLvlProj;
    private String ovrdAcadLvlAll;
    private String eligToEnroll;
    private String ovrdMaxUnits;
    private BigDecimal maxTotalUnit;
    private BigDecimal maxNogpaUnit;
    private BigDecimal maxAuditUnit;
    private BigDecimal maxWaitUnit;
    private BigDecimal minTotalUnit;
    private String ovrdBillUnits;
    private BigDecimal projBillUnt;
    private BigDecimal untTakenPrgrss;
    private BigDecimal untPassdPrgrss;
    private BigDecimal untTakenGpa;
    private BigDecimal untPassdGpa;
    private BigDecimal untTakenNogpa;
    private BigDecimal untPassdNogpa;
    private BigDecimal untInprogGpa;
    private BigDecimal untInprogNogpa;
    private BigDecimal gradePoints;
    private BigDecimal untAudit;
    private BigDecimal untTrnsfr;
    private BigDecimal trfTakenGpa;
    private BigDecimal trfTakenNogpa;
    private BigDecimal trfPassedGpa;
    private BigDecimal trfPassedNogpa;
    private BigDecimal trfGradePoints;
    private BigDecimal untTestCredit;
    private BigDecimal untOther;
    private BigDecimal untTakenFa;
    private BigDecimal untPassdFa;
    private BigDecimal untTakenFaGpa;
    private BigDecimal gradePointsFa;
    private BigDecimal untTermTot;
    private String resetCumStats;
    private BigDecimal totTakenPrgrss;
    private BigDecimal totPassdPrgrss;
    private BigDecimal totTakenGpa;
    private BigDecimal totPassdGpa;
    private BigDecimal totTakenNogpa;
    private BigDecimal totPassdNogpa;
    private BigDecimal totInprogGpa;
    private BigDecimal totInprogNogpa;
    private BigDecimal totAudit;
    private BigDecimal totTrnsfr;
    private BigDecimal totTestCredit;
    private BigDecimal totOther;
    private BigDecimal totCumulative;
    private BigDecimal totGradePoints;
    private BigDecimal totTakenFa;
    private BigDecimal totPassdFa;
    private BigDecimal totTakenFaGpa;
    private BigDecimal totGrdPointsFa;
    private String formOfStudy;
    private String termType;
    private BigDecimal classRankNbr;
    private BigDecimal classRankTot;
    private String selGroup;
    private String tuitCalcReq;
    private LocalDateTime tuitCalcDttm;
    private String faStatsCalcReq;
    private LocalDateTime faStatsCalcDttm;
    private String faEligibility;
    private String billingCareer;
    private BigDecimal unitMultiplier;
    private String acadYear;
    private String acadGroupAdvis;
    private BigDecimal curResidentTerms;
    private BigDecimal trfResidentTerms;
    private BigDecimal cumResidentTerms;
    private String acadPlan;
    private String acadPlanName;
    private LocalDateTime transmitDate;
    private String transmitStatus;
    private String fiscalYear;
    private LocalDateTime lastUpdtDttm;
    private String userId;
    private String updateReason;
    private String updateType;
    private String terminalCourse;
}
