package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsCsxEpayInqry entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsCsxEpayInqryDto {
    private String emplid;
    private String campusId;
    private String name;
    private String acadCareer;
    private String intakeYear;
    private String itemTerm;
    private String accountNbr;
    private BigDecimal dueAmt;
    private LocalDateTime dueDt;
    private BigDecimal balanceAmt;
    private String accountNbr1;
    private BigDecimal itemAmt1;
    private String currentTerm;
    private String currentYear;
}
