package valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO class for USP PAYMENT EPAYMENT OCS MODIF Response.
 */
@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UspPaymentEpaymentOcsModifResponse {
    private String rc;
    private String trxTypeId;
	private String thnAkd;
    private String semAkd;
    private LocalDateTime dueDate;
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
	private String areaCode;
    private String areaName; 
	private String emplId;
}
