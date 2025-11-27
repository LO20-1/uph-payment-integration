package valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class ReversalPaymentRequest {
    String studentId;
	BigDecimal trxAmount;
	BigDecimal admin;
	String trxSeqNumber;
	LocalDate tglReversal;
	LocalTime jamReversal;
	String caId;
	String channelCode;
	String pemanggil;
}
