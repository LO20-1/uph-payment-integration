package valid.uph.payment.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PS_U_SF_WP_EMAIL entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfWpEmailDto {
    private String institution;
    private String acadCareer;
    private String emailType;
    private Long messageSetNbr;
    private Long messageNbr;
    private String smtpHostname;
    private int smtpPort;
    private String encryptMode;
    private String emailAddr;
    private String password;
    private String emailCc;
    private String emailBcc;
    private String wlSubject;
}
