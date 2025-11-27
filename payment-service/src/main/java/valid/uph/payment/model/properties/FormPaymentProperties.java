package valid.uph.payment.model.properties;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class FormPaymentProperties extends StudentCreditProperties {
    private String nama;
    private BigDecimal trxAmount;
    private BigDecimal admin;
    private String trxSeqNumber;
    private String tglBayar;
    private String jamBayar;
    private String thnAkd;
    private Short semAkd;
}
