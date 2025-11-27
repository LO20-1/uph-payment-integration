package valid.uph.webapp.model.request.auth;

import lombok.Data;

@Data
public class ForgotPasswordRequestDto {
    private String username;
    private String passwordQuestion;
    private String passwordAnswer;
}
