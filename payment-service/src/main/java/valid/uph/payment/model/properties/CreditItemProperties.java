package valid.uph.payment.model.properties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreditItemProperties {
    private String accountNbr;
    private String appliedAmt;
    private Integer subItemCount = 0;
}
