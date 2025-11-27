package valid.uph.webapp.model.request.auth;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import lombok.Data;

@Data
public class UpdateUserDto {

    @NotBlank
    private String username;

    @NotNull
    @Positive
    private Long roleId;

    @NotBlank
    private String email;

    private String password;
    private String passwordQuestion;
    private String passwordAnswer;
}
