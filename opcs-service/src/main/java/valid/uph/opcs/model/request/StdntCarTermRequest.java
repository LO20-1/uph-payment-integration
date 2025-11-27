package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * DTO for creating or updating a PsStdntCarTerm entity.
 */
@Data
public class StdntCarTermRequest extends BaseRequest {

    @NotBlank
    @Size(max = 11)
    private String emplid;

    @Size(max = 6)
    private String acadCareer;

    @Size(max = 4)
    private String institution;

    @Size(max = 6)
    private String strm;

    private LocalDateTime regCardDate;

    @Size(max = 4)
    private String withdrawCode;

    @Size(max = 10)
    private String withdrawReason;

    private LocalDateTime withdrawDate;

    private LocalDateTime lastDateAttended;

    private BigDecimal stdntCarNbr;

    @Size(max = 6)
    private String acadProgPrimary;

    @Size(max = 1)
    private String acadLoadAppr;

    @Size(max = 3)
    private String academicLoad;

    @Size(max = 1)
    private String faLoad;

    @Size(max = 4)
    private String acadLevelProj;

    @Size(max = 4)
    private String acadLevelBot;

    @Size(max = 4)
    private String acadLevelEot;

    @Size(max = 4)
    private String nsldsLoanYear;

    @Size(max = 4)
    private String ovrdAcadLvlProj;

    @Size(max = 4)
    private String ovrdAcadLvlAll;

    @Size(max = 1)
    private String eligToEnroll;

    @Size(max = 1)
    private String ovrdMaxUnits;

    private BigDecimal maxTotalUnit;

    private BigDecimal maxNogpaUnit;

    private BigDecimal maxAuditUnit;

    private BigDecimal maxWaitUnit;

    private BigDecimal minTotalUnit;

    @Size(max = 1)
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

    @Size(max = 1)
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

    @Size(max = 3)
    private String formOfStudy;

    @Size(max = 3)
    private String termType;

    private BigDecimal classRankNbr;

    private BigDecimal classRankTot;

    @Size(max = 4)
    private String selGroup;

    @Size(max = 1)
    private String tuitCalcReq;

    private LocalDateTime tuitCalcDttm;

    @Size(max = 1)
    private String faStatsCalcReq;

    private LocalDateTime faStatsCalcDttm;

    @Size(max = 1)
    private String faEligibility;

    @Size(max = 4)
    private String billingCareer;

    private BigDecimal unitMultiplier;

    @Size(max = 4)
    private String acadYear;

    @Size(max = 4)
    private String acadGroupAdvis;

    private BigDecimal curResidentTerms;

    private BigDecimal trfResidentTerms;

    private BigDecimal cumResidentTerms;

    @Size(max = 10)
    private String acadPlan;

    @Size(max = 35)
    private String acadPlanName;

    private LocalDateTime transmitDate;

    @Size(max = 1)
    private String transmitStatus;

    @Size(max = 4)
    private String fiscalYear;

    private LocalDateTime lastUpdtDttm;

    @Size(max = 30)
    private String userId;

    @Size(max = 20)
    private String updateReason;

    @Size(max = 4)
    private String updateType;

    @Size(max = 3)
    private String terminalCourse;
}
