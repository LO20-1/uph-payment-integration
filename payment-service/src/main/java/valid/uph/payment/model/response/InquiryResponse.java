package valid.uph.payment.model.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * A response class value for inquiry.
 */
@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class InquiryResponse {

    private String responCode;

    private String responDescription;

    private String studentId;

    private String nama;

    private String trxAmount;

    private String caId;

    private String channelCode;

    private String ketItemRow1;

    private String itemRow1;

    private String ketItemRow2;

    private String itemRow2;

    private String ketItemRow3;

    private String itemRow3;

    private String ketItemRow4;

    private String itemRow4;

    private String ketItemRow5;

    private String itemRow5;

    private String dueDate;

    private String areaCode;

    private String areaName;
}
