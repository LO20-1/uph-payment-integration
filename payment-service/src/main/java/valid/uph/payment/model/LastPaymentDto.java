package valid.uph.payment.model;

import lombok.Getter;
import lombok.Setter;
import java.time.LocalDateTime;

@Getter
@Setter
public class LastPaymentDto {

    private String lastTrxSeqNumber;
    private LocalDateTime lastPaymentDatetime;
}

