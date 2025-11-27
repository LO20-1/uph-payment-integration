package valid.uph.payment.model.properties;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CreditBalanceProperties {

    private String inquiryId;

    private String kdPiut;

    private BigDecimal saldoPiutang;

    public CreditBalanceProperties(String inquiryId, String kdPiut, BigDecimal saldoPiutang) {
        this.inquiryId = inquiryId;
        this.kdPiut = kdPiut;
        this.saldoPiutang = saldoPiutang;
    }
}
