package valid.uph.webapp.model.request.auth;

import lombok.Data;

@Data
public class RegisterDto {
    private String username;
    private String password;
    private String email;
    private String passwordQuestion;
    private String passwordAnswer;
    private Long roleId;
}