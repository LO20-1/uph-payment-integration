package valid.uph.webapp.model.request.auth;

import lombok.Data;

@Data
public class LoginDto {
    private String username;
    private String password;
}
