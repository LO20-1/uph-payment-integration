package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import valid.uph.opcs.entity.id.PsSfWpEmailId;

/**
 * PS_U_SF_WP_EMAIL entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_SF_WP_EMAIL", schema = "SYSADM")
@IdClass(PsSfWpEmailId.class)
public class PsSfWpEmail {

    @Id
    @Column(name = "INSTITUTION", length = 5, nullable = false)
    private String institution;

    @Id
    @Column(name = "ACAD_CAREER", length = 4, nullable = false)
    private String acadCareer;

    @Id
    @Column(name = "U_EMAIL_TYPE", length = 1, nullable = false)
    private String emailType;

    @Column(name = "MESSAGE_SET_NBR", nullable = false)
    private Long messageSetNbr;

    @Column(name = "MESSAGE_NBR", nullable = false)
    private Long messageNbr;

    @Column(name = "U_SMTP_HOSTNAME", length = 254, nullable = false)
    private String smtpHostname;

    @Column(name = "U_SMTP_PORT", nullable = false)
    private Long smtpPort;

    @Column(name = "U_ENCRYPT_MODE", length = 3, nullable = false)
    private String encryptMode;

    @Column(name = "EMAIL_ADDR", length = 70, nullable = false)
    private String emailAddr;

    @Column(name = "PASSWORD", length = 254, nullable = false)
    private String password;

    @Column(name = "EMAIL_CC", length = 254, nullable = false)
    private String emailCc;

    @Column(name = "EMAIL_BCC", length = 254, nullable = false)
    private String emailBcc;

    @Column(name = "WL_SUBJECT", length = 254, nullable = false)
    private String wlSubject;
}
