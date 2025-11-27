package valid.uph.payment.model.response;

import java.math.BigDecimal;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * A response class value for payment.
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class PaymentResponse {
    private String responCode;

    private String responDescription;

    private String studentId;

    private String nama;

    private String trxAmount;

    private String caId;

    private String channelCode;

    private String mlpoRef;

    private String admin;

    private String jamBayar;

    private String tglBayar;

    private String ketItemRow1;

    private BigDecimal itemRow1;

    private String ketItemRow2;

    private BigDecimal itemRow2;

    private String ketItemRow3;

    private BigDecimal itemRow3;

    private String ketItemRow4;

    private BigDecimal itemRow4;

    private String ketItemRow5;

    private BigDecimal itemRow5;

    private String dueDate;

    private String areaCode;

    private String areaName;
}
