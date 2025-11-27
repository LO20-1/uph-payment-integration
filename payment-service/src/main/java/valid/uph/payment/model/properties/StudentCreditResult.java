package valid.uph.payment.model.properties;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentCreditResult {
    private String rc;
    private String nama;
    private BigDecimal trxAmountMoney;
    private String ketItemrow1;
    private String ketItemrow2;
    private String ketItemrow3;
    private String ketItemrow4;
    private String ketItemrow5;
    private BigDecimal itemRow1;
    private BigDecimal itemRow2;
    private BigDecimal itemRow3;
    private BigDecimal itemRow4;
    private BigDecimal itemRow5;
    private String areaCode;
    private String areaName;
    private String emplid;
    private String trxTypeId;
}
