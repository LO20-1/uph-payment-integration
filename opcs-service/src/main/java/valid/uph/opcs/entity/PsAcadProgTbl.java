package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Data;

@Entity
@Table(name = "PS_ACAD_PROG_TBL")
@Data
public class PsAcadProgTbl {

    @Id
    @Column(name = "INSTITUTION")
    private String institution;

    @Column(name = "ACAD_PROG")
    private String acadProg;

    @Column(name = "EFFDT")
    private String effdt;

    @Column(name = "EFF_STATUS")
    private String effStatus;

    @Column(name = "DESCR")
    private String descr;

    @Column(name = "DESCRSHORT")
    private String descrShort;

    @Column(name = "ACAD_CAREER")
    private String acadCareer;

    @Column(name = "ACAD_CALENDAR_ID")
    private String acadCalendarId;

    @Column(name = "ADVISOR_EDIT")
    private String advisorEdit;

    @Column(name = "LEVEL_LOAD_RULE")
    private String levelLoadRule;

    @Column(name = "ACAD_GROUP")
    private String acadGroup;

    @Column(name = "ACAD_PLAN")
    private String acadPlan;

    @Column(name = "CAMPUS")
    private String campus;

    @Column(name = "FIRST_TERM_VALID")
    private String firstTermValid;

    @Column(name = "CAR_PTR_EXC_RULE")
    private String carPtrExcRule;

    @Column(name = "CAR_PTR_EXC_FG")
    private String carPtrExcFg;

    @Column(name = "FA_PRIMACY_NBR")
    private String faPrimacyNbr;

    @Column(name = "FA_ELIGIBILITY")
    private String faEligibility;

    @Column(name = "PROG_NORM_COMPLTN")
    private String progNormCompltn;

    @Column(name = "RESIDENCY_REQ")
    private String residencyReq;

    @Column(name = "CIP_CODE")
    private String cipCode;

    @Column(name = "HEGIS_CODE")
    private String hegisCode;

    @Column(name = "CRSE_COUNT_ENRL")
    private String crseCountEnrl;

    @Column(name = "CRSE_COUNT_MIN")
    private String crseCountMin;

    @Column(name = "ACAD_ORG")
    private String acadOrg;

    @Column(name = "SPLIT_OWNER")
    private String splitOwner;

    @Column(name = "ACAD_PROG_DUAL")
    private String acadProgDual;

    @Column(name = "GRADING_SCHEME")
    private String gradingScheme;

    @Column(name = "GRADING_BASIS")
    private String gradingBasis;

    @Column(name = "GRADE_TRANSFER")
    private String gradeTransfer;

    @Column(name = "TRANSCRIPT_LEVEL")
    private String transcriptLevel;

    @Column(name = "ACAD_STDNG_RULE")
    private String acadStdngRule;

    @Column(name = "ASSOC_PROG_AS")
    private String assocProgAs;

    @Column(name = "CALC_AS_BATCH_ONLY")
    private String calcAsBatchOnly;

    @Column(name = "OBEY_FULLY_GRD_AS")
    private String obeyFullyGrdAs;

    @Column(name = "EXCL_TRM_CAT_AS_1")
    private String exclTrmCatAs1;

    @Column(name = "EXCL_TRM_CAT_AS_2")
    private String exclTrmCatAs2;

    @Column(name = "EXCL_TRM_CAT_AS_3")
    private String exclTrmCatAs3;

    @Column(name = "HONOR_AWARD_RULE")
    private String honorAwardRule;

    @Column(name = "ASSOC_PROG_HA")
    private String assocProgHa;

    @Column(name = "CALC_HA_BATCH_ONLY")
    private String calcHaBatchOnly;

    @Column(name = "OBEY_FULLY_GRD_HA")
    private String obeyFullyGrdHa;

    @Column(name = "EXCL_TRM_CAT_HA_1")
    private String exclTrmCatHa1;

    @Column(name = "EXCL_TRM_CAT_HA_2")
    private String exclTrmCatHa2;

    @Column(name = "EXCL_TRM_CAT_HA_3")
    private String exclTrmCatHa3;

    @Column(name = "HONOR_DT_FG")
    private String honorDtFg;

    @Column(name = "INCOMPLETE_GRADE")
    private String incompleteGrade;

    @Column(name = "LAPSE_GRADE")
    private String lapseGrade;

    @Column(name = "LAPSE_TO_GRADE")
    private String lapseToGrade;

    @Column(name = "LAPSE_DAYS")
    private String lapseDays;

    @Column(name = "LAPSE_NOTE_ID")
    private String lapseNoteId;

    @Column(name = "PRINT_LAPSE_DATE")
    private String printLapseDate;

    @Column(name = "CMPLTD_NOTE_ID")
    private String cmpltdNoteId;

    @Column(name = "PRINT_CMPLTD_DATE")
    private String printCmpltdDate;

    @Column(name = "REPEAT_RULE")
    private String repeatRule;

    @Column(name = "REPEAT_GRD_CK")
    private String repeatGrdCk;

    @Column(name = "CANCEL_REASON")
    private String cancelReason;

    @Column(name = "WD_WO_PEN_REASON")
    private String wdWoPenReason;

    @Column(name = "WD_W_PEN_GRD_BAS")
    private String wdWPenGrdBas;

    @Column(name = "WD_W_PEN_GRADE")
    private String wdWPenGrade;

    @Column(name = "WD_W_PEN2_GRADE")
    private String wdWPen2Grade;

    @Column(name = "WD_W_PEN2_GRD_BAS")
    private String wdWPen2GrdBas;

    @Column(name = "DROP_RET_RSN")
    private String dropRetRsn;

    @Column(name = "DROP_PEN_GRADE")
    private String dropPenGrade;

    @Column(name = "DROP_PEN_GRADE_2")
    private String dropPenGrade2;

    @Column(name = "DROP_PEN_GRD_BAS")
    private String dropPenGrdBas;

    @Column(name = "DROP_PEN_GRD_BAS_2")
    private String dropPenGrdBas2;

    @Column(name = "OEE_IND")
    private String oeeInd;

    @Column(name = "REPEAT_ENRL_CTL")
    private String repeatEnrlCtl;

    @Column(name = "REPEAT_ENRL_SUSP")
    private String repeatEnrlSusp;

    @Column(name = "REPEAT_GRD_SUSP")
    private String repeatGrdSusp;

    @Column(name = "REPEAT_CRSE_ERROR")
    private String repeatCrseError;

    @Column(name = "SSR_LAST_PRS_DT")
    private String ssrLastPrsDt;

    @Column(name = "SSR_LAST_ADM_TERM")
    private String ssrLastAdmTerm;

    @Column(name = "SSR_GRAD_SETP_OVRD")
    private String ssrGradSetpOvrd;

    @Column(name = "SSR_GRAD_CHRG_FEE")
    private String ssrGradChrgFee;

    @Column(name = "SSR_GRAD_PAY_REQ")
    private String ssrGradPayReq;

    @Column(name = "FEE_CODE")
    private String feeCode;

    @Column(name = "PROG_REASON")
    private String progReason;

    @Column(name = "SSR_USE_GRAD_TRACK")
    private String ssrUseGradTrack;

    @Column(name = "SSR_GRAD_STATUS")
    private String ssrGradStatus;

    @Column(name = "SAA_WHIF_DISP_ADVR")
    private String saaWhifDispAdvr;

    @Column(name = "SAA_WHIF_DISP_PREM")
    private String saaWhifDispPrem;

    @Column(name = "SAA_WHIF_DISP_STD")
    private String saaWhifDispStd;
}
