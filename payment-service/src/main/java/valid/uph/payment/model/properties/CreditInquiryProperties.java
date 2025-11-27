package valid.uph.payment.model.properties;

import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreditInquiryProperties extends StudentCreditProperties {
    private String strm;
    private Short flagUpdateKuota;
}
