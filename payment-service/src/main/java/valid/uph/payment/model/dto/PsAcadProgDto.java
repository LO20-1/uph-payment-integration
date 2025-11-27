package valid.uph.payment.model.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsAcadProg entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsAcadProgDto {

    private String emplid;
    private String acadCareer;
    private Long stdntCarNbr;
    private LocalDateTime effdt;
    private Long effseq;
    private String institution;
    private String acadProg;
    private String progStatus;
    private String progAction;
    private LocalDateTime actionDt;
    private String progReason;
    private String admitTerm;
    private String expGradTerm;
    private String reqTerm;
    private String acadLoadAppr;
    private String campus;
    private String degrChkoutStat;
    private String completionTerm;
    private String acadProgDual;
    private String jointProgAppr;
    private String admApplNbr;
    private Long applProgNbr;
    private String dataFromAdmAppl;
    private String ssrRsCanditNbr;
    private Long ssrAptInstance;
    private String ssrYrOfProg;
    private String ssrShift;
    private String ssrCohortId;
    private String sccRowAddOprid;
    private LocalDateTime sccRowAddDttm;
    private String sccRowUpdOprid;
    private LocalDateTime sccRowUpdDttm;
}
