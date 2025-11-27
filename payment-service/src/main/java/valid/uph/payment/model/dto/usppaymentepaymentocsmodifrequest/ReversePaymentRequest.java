package valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;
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
public class ReversePaymentRequest {
    String emplidParse;
    BigDecimal trxAmount;
    String sofiCode;
    String seqNum;
    LocalDateTime trxDateTime;
}
