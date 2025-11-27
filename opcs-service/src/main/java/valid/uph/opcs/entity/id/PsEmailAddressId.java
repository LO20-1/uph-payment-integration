package valid.uph.opcs.entity.id;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for PS_EMAIL_ADDRESSES entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class PsEmailAddressId {
    private String emplid;
    private String eAddrType;
}
