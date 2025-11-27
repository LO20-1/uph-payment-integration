package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsAdmApplProgDto entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsAdmApplProgDto {

    private String emplid;
    private String acadCareer;
    private BigDecimal stdntCarNbr;
    private String admApplNbr;
    private BigDecimal applProgNbr;
    private LocalDate effdt;
    private BigDecimal effseq;
    private String institution;
    private String acadProg;
    private String progStatus;
    private String progAction;
    private LocalDate actionDt;
    private String progReason;
    private String admitTerm;
    private String expGradTerm;
    private String reqTerm;
    private String acadLoadAppr;
    private String campus;
    private String acadProgDual;
    private String jointProgAppr;
    private String ssrRsCanditNbr;
    private BigDecimal ssrAptInstance;
    private String ssrYrOfProg;
    private String ssrShift;
    private String ssrCohortId;
    private String sccRowAddOprid;
    private LocalDateTime sccRowAddDttm;
    private String sccRowUpdOprid;
    private LocalDateTime sccRowUpdDttm;
}