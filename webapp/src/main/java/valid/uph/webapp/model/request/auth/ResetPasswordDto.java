package valid.uph.webapp.model.request.auth;

import lombok.Data;

@Data
public class ResetPasswordDto {
    private String username;
    private String newPassword;
}
