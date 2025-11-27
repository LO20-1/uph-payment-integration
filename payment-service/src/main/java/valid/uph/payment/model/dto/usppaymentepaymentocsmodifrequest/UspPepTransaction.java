package valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest;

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
public class UspPepTransaction {
    private String hasilWeb;
    private LocalDateTime finishCallingWebService;
}
