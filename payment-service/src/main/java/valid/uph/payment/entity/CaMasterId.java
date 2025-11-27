package valid.uph.payment.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Composite key for CA_Master.
 */
@Data
public class CaMasterId implements Serializable {

    private String caId;
    private LocalDateTime beginEffectiveDate;
    private LocalDateTime endEffectiveDate;
}
