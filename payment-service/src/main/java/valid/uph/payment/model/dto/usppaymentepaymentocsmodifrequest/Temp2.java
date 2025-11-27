package valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest;

import java.math.BigDecimal;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class Temp2 {
    private String kdPiut;
    private BigDecimal saldoPiutang;
}