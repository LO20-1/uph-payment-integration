package valid.uph.payment.entity;

import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for ScreenLayoutMaster entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class ScreenLayoutMasterId implements Serializable {

    private Short screenLayoutId;
    private Short rowNo;
    private String kdPiut;
}
