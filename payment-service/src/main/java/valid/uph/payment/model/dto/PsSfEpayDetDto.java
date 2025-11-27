package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsSfEpayDet entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfEpayDetDto {

    private String businessUnit;
    private String emplid;
    private String campusId;
    private String itemType;
    private String descr;
    private BigDecimal usfFaAmt;
    private LocalDateTime dueDate;
}
