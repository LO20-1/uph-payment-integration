package valid.uph.webapp.model.id;

import java.io.Serializable;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for UserRolePrivilege entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class UserRolePrivilegeId implements Serializable {

    private Long roleId;

    private Long privilegeMenuId;
}