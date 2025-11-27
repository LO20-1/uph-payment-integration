package valid.uph.webapp.model.dto;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import valid.uph.webapp.model.UserPrivilegeMenu;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UserPrivilegeDto {
    private Long privilegeId;
    private String privilegeName;
    private List<UserPrivilegeMenu> menus;
}
