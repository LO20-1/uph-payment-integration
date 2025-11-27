package valid.uph.webapp.model.request.user;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserRolePrivilegeRequest {
    private Long roleId;
    private List<Long> privilegeMenuId;
}
