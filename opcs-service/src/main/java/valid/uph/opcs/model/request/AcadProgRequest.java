package valid.uph.opcs.model.request;

import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Request class for creating AcadProg.
 */
@Data
public class AcadProgRequest extends BaseRequest {

    @Size(min = 1, max = 11)
    private String emplid;

    @Size(min = 1, max = 4)
    private String acadCareer;

    private Long stdntCarNbr;

    private String effdt;

    private Long effseq;

    @Size(min = 1, max = 5)
    private String institution;

    @Size(min = 1, max = 5)
    private String acadProg;

    @Size(min = 1, max = 4)
    private String progStatus;

    @Size(min = 1, max = 4)
    private String progAction;

    private String actionDt;

    @Size(min = 1, max = 4)
    private String progReason;

    @Size(min = 1, max = 4)
    private String admitTerm;

    @Size(min = 1, max = 4)
    private String expGradTerm;

    @Size(min = 1, max = 4)
    private String reqTerm;

    @Size(min = 1, max = 1)
    private String acadLoadAppr;

    @Size(min = 1, max = 5)
    private String campus;

    @Size(min = 1, max = 2)
    private String degrChkoutStat;

    @Size(min = 1, max = 4)
    private String completionTerm;

    @Size(min = 1, max = 5)
    private String acadProgDual;

    @Size(min = 1, max = 1)
    private String jointProgAppr;

    @Size(min = 1, max = 8)
    private String admApplNbr;

    private Long applProgNbr;

    @Size(min = 1, max = 1)
    private String dataFromAdmAppl;

    @Size(min = 1, max = 12)
    private String ssrRsCanditNbr;

    private Long ssrAptInstance;

    @Size(min = 1, max = 4)
    private String ssrYrOfProg;

    @Size(min = 1, max = 12)
    private String ssrShift;

    @Size(min = 1, max = 12)
    private String ssrCohortId;

    @Size(min = 1, max = 30)
    private String sccRowAddOprid;

    private String sccRowAddDttm;

    @Size(min = 1, max = 30)
    private String sccRowUpdOprid;

    private String sccRowUpdDttm;
}
