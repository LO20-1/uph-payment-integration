package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

/**
 * Request class for PsSfWpEmail.
 */
@Data
public class WpEmailRequest extends BaseRequest {

    @NotBlank
    private String institution;

    @NotBlank
    private String acadCareer;

    @NotBlank
    private String emailType;

    @NotBlank
    private Long messageSetNbr;

    @NotBlank
    private Long messageNbr;

    @NotBlank
    private String smtpHostname;

    @NotBlank
    private Long smtpPort;

    @NotBlank
    private String encryptMode;

    @NotBlank
    private String emailAddr;

    @NotBlank
    private String password;

    @NotBlank
    private String emailCc;

    @NotBlank
    private String emailBcc;

    @NotBlank
    private String wlSubject;
}
