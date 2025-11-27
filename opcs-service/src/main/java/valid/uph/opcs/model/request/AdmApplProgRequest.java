package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for updating PsAdmApplProg.
 */
@Data
public class AdmApplProgRequest extends BaseRequest {

    @NotBlank
    private String emplid;

    @NotBlank
    private String acadCareer;

    @NotNull
    private BigDecimal stdntCarNbr;

    @NotBlank
    private String admApplNbr;

    @NotNull
    private BigDecimal applProgNbr;

    @NotNull
    private LocalDate effdt;

    @NotNull
    private BigDecimal effseq;

    @NotBlank
    private String institution;

    @NotBlank
    private String acadProg;

    @NotBlank
    private String progStatus;

    @NotBlank
    private String progAction;

    private LocalDate actionDt;

    @NotBlank
    private String progReason;

    @NotBlank
    private String admitTerm;

    @NotBlank
    private String expGradTerm;

    @NotBlank
    private String reqTerm;

    @NotBlank
    private String acadLoadAppr;

    @NotBlank
    private String campus;

    @NotBlank
    private String acadProgDual;

    @NotBlank
    private String jointProgAppr;

    @NotBlank
    private String ssrRsCanditNbr;

    private BigDecimal ssrAptInstance;

    @NotBlank
    private String ssrYrOfProg;

    @NotBlank
    private String ssrShift;

    @NotBlank
    private String ssrCohortId;

    @NotBlank
    private String sccRowAddOprid;

    private LocalDateTime sccRowAddDttm;

    @NotBlank
    private String sccRowUpdOprid;

    private LocalDateTime sccRowUpdDttm;
}
