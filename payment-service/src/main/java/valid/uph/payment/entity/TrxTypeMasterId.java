package valid.uph.payment.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for TrxTypeMaster entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class TrxTypeMasterId implements Serializable {

    private String trxTypeId;
    private LocalDateTime beginEffectiveDate;
    private LocalDateTime endEffectiveDate;
}
