package valid.uph.payment.model.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO class for PS_U_SF_EPAYINQRY.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfEpayInqryDto implements Serializable {

    private String emplid;
    private String campusId;
    private String name;
    private String acadCareer;
    private String acadProg;
    private String acadYear;
    private String strm;
    private String acadYearCl;
    private String itemType;
    private String itemNbr;
    private String descr;
    private BigDecimal uSffmaamt;
    private LocalDateTime dueDt;
    private String businessUnit;
    private LocalDateTime sccRowAddDttm;
}
