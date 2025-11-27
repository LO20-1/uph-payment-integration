package valid.uph.opcs.entity.id;

import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for PS_U_SF_WP_MTHDMST entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class WpMethodMasterId implements Serializable {

    private String institution;
    private String caId;
    private Long paymentChannel;
    private String paymentMethodCategory;
    private String intermediaryCode;
    private String paymentMethodId;
}
