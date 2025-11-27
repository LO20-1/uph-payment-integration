package valid.uph.opcs.entity.id;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for PS_U_SF_WP_EMAIL entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class PsSfWpEmailId {
    private String institution;
    private String acadCareer;
    private String emailType;
}
