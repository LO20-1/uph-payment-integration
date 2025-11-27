package valid.uph.payment.model.properties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FormPurchasingProperties extends StudentCreditProperties {
    private String thnAkd;
    private Short semAkd;
}
