package valid.uph.webapp.model.request.user;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class UserPrivilegeMenuRequest {

    private Long privilegeId;
    private String privilegeMenuName;
}
