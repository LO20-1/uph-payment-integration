package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsCsxEpayVw entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsCsxEpayVwDto {

    private String emplid;

    private String campusId;

    private String accountNbr;

    private BigDecimal accountBalance;

    private BigDecimal itemAmt;

    private BigDecimal appliedAmt;

    private LocalDate dueDt;

    private String itemTerm;
}
