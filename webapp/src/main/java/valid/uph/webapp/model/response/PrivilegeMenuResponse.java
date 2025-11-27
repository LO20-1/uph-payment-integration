package valid.uph.webapp.model.response;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import valid.uph.webapp.model.dto.UserPrivilegeDto;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PrivilegeMenuResponse {
    List<UserPrivilegeDto> privilegeList;
}
