package valid.uph.webapp.model.id;

import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for UserPrivilegeMenu entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class UserPrivilegeMenuId {
    private Long privilegeMenuId;

    private Long privilegeId;

}
