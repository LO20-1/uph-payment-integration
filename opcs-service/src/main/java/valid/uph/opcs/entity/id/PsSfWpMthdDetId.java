package valid.uph.opcs.entity.id;

import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for PS_U_SF_WP_MTHDDET entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class PsSfWpMthdDetId implements Serializable {
    private String paymentMethodId;
    private LocalDateTime effectiveDate;
}
