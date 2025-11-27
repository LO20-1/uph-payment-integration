package valid.uph.opcs.model.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Setter
@Getter
public class LogoutSessionDto {
    private String emplid;
    private String ipAddress;
    private String sessionId;
    private String loginStatus;
}