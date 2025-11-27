package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.payment.entity.CsxInquiryProjection;

/**
 * DTO for CsxInquiry entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CsxInquiryDto {

    private String emplid;
    private String campusId;
    private String name;
    private String acadCareer;
    private String intakeYear;
    private String itemTerm;
    private String accountNbr;
    private LocalDateTime dueDt;
    private String currentTerm;
    private String currentYear;
    private String accountNbr1;
    private BigDecimal itemAmt;
    private BigDecimal appliedAmt;
    private BigDecimal accountBalance;
    private BigDecimal dueAmt;
    private BigDecimal itemAmt1;

    public CsxInquiryDto(CsxInquiryProjection projection) {
        this.emplid = projection.getEmplid();
        this.campusId = projection.getCampusId();
        this.name = projection.getName();
        this.acadCareer = projection.getAcadCareer();
        this.intakeYear = projection.getIntakeYear();
        this.itemTerm = projection.getItemTerm();
        this.accountNbr = projection.getAccountNbr();
        this.dueDt = projection.getDueDt();
        this.currentTerm = projection.getCurrentTerm();
        this.currentYear = projection.getCurrentYear();
        this.accountNbr1 = projection.getAccountNbr1();
        this.itemAmt = projection.getItemAmt();
        this.appliedAmt = projection.getAppliedAmt();
        this.accountBalance = projection.getAccountBalance();
        this.dueAmt = projection.getDueAmt();
        this.itemAmt1 = projection.getItemAmt1();
    }
}
