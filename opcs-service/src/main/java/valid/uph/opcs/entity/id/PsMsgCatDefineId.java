package valid.uph.opcs.entity.id;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for PSMSGCATDEFN entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class PsMsgCatDefineId {

    private Long messageSetNbr;
    private Long messageNbr;
}
