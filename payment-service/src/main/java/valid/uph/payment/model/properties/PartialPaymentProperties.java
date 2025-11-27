package valid.uph.payment.model.properties;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class PartialPaymentProperties {
    private String acountNbr;
    private String accountNbr1;
    private BigDecimal appliedAmt;
    private BigDecimal itemAmt1;
    private BigDecimal itemAmt;
    private Integer subItemCount;
    private Integer urutan;
}
