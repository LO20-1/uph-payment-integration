package valid.uph.opcs.entity.id;

import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for PS_U_SF_CA_ID entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class PsSfVendorMstId implements Serializable {

    private String institution;

    private String caId;
}
