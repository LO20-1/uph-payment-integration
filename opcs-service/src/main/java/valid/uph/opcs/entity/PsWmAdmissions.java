package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_WMADMISSIONS entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_WMADMISSIONS", schema = "INTERFACE")
public class PsWmAdmissions {

    @Id
    @Column(name = "ID", nullable = false)
    private Long id;

    @Column(name = "OACCESS", nullable = false)
    private Long oaccess = 0L;

    @Column(name = "SUBJECT", length = 255)
    private String subject;

    @Column(name = "ALIAS", length = 255)
    private String alias;

    @Column(name = "EMPLID", length = 11)
    private String emplid;

    @Column(name = "NO_REG", length = 15)
    private String noReg;

    @Column(name = "EMAIL", length = 70)
    private String email;

    @Column(name = "PASSWORD", length = 100)
    private String password;

    @Column(name = "BLOCK", nullable = false)
    private Long block = 0L;

    @Column(name = "LASTVIEWDATE")
    private LocalDateTime lastViewDate;

    @Column(name = "LASTVISITDATE")
    private LocalDateTime lastVisitDate;

    @Column(name = "FIRST_NAME", length = 30)
    private String firstName;

    @Column(name = "MIDDLE_NAME", length = 30)
    private String middleName;

    @Column(name = "LAST_NAME", length = 30)
    private String lastName;

    @Column(name = "PHONE", length = 24)
    private String phone;

    @Column(name = "MOBILE", length = 24)
    private String mobile;

    @Column(name = "EXT_ORG_ID", length = 11)
    private String extOrgId;

    @Column(name = "SCHOOL_NAME", length = 100)
    private String schoolName;

    @Column(name = "PROPRIETORSHIP", length = 4)
    private String proprietorship;

    @Column(name = "CITIZENSHIP", length = 3)
    private String citizenship;

    @Column(name = "INSTITUTION", length = 5)
    private String institution;

    @Column(name = "ACAD_CAREER", length = 4, nullable = false)
    private String acadCareer;

    @Column(name = "ACAD_PROG", length = 5, nullable = false)
    private String acadProg;

    @Column(name = "ADMIT_TERM", length = 4, nullable = false)
    private String admitTerm;

    @Column(name = "AID_YEAR", length = 4, nullable = false)
    private String aidYear;

    @Column(name = "APPL_FEE_TYPE", length = 3, nullable = false)
    private String applFeeType;

    @Column(name = "BASIS_ADMIT_CODE", length = 5, nullable = false)
    private String basisAdmitCode;

    @Column(name = "BATCHID")
    private Long batchId;

    @Column(name = "TEST_ENGLISH", nullable = false)
    private Long testEnglish = 0L;

    @Column(name = "EMAIL_RESET", length = 70)
    private String emailReset;

    @Column(name = "PAYMENT", nullable = false)
    private Long payment = 0L;

    @Column(name = "NO_FORM", length = 16)
    private String noForm;

    @Column(name = "PAYMENT_BY")
    private Long paymentBy = 0L;

    @Column(name = "PAYMENTDATE")
    private LocalDateTime paymentDate;

    @Column(name = "AMOUNT", nullable = false)
    private Long amount = 0L;

    @Column(name = "TRANSACTION_NO", length = 64)
    private String transactionNo;

    @Column(name = "REVERSALDATE")
    private LocalDateTime reversalDate;

    @Column(name = "CONTENT")
    private String content;

    @Column(name = "CONFIRM", nullable = false)
    private Long confirm = 0L;

    @Column(name = "CONFIRMDATE")
    private LocalDateTime confirmDate;

    @Column(name = "CONFIRMUPH_BY")
    private Long confirmUphBy;

    @Column(name = "CONFIRMUPHDATE")
    private LocalDateTime confirmUphDate;

    @Column(name = "VALIDATE_MM_LOG", nullable = false)
    private Long validateMmLog = 0L;

    @Column(name = "VALIDATE_MM_BY")
    private Long validateMmBy;

    @Column(name = "VALIDATEMMDATE")
    private LocalDateTime validateMmDate;

    @Column(name = "U_TRANSFERRED", nullable = false)
    private Long transferred = 0L;

    @Column(name = "TRANSFER_GROUP", nullable = false)
    private Long transferGroup = 0L;

    @Column(name = "PROMO_ID", nullable = false)
    private Long promoId = 0L;

    @Column(name = "COMMENTARY", length = 100)
    private String commentary;

    @Column(name = "LANGUAGE", length = 7, nullable = false)
    private String language;

    @Column(name = "STATE", nullable = false)
    private Long state = 0L;

    @Column(name = "ORDERING", nullable = false)
    private Long ordering = 0L;

    @Column(name = "CATID", nullable = false)
    private Long catid = 0L;

    @Column(name = "FEATURED", nullable = false)
    private Long featured = 0L;

    @Column(name = "CHECKED_OUT", nullable = false)
    private Long checkedOut = 0L;

    @Column(name = "CHECKED_OUT_TIME")
    private LocalDateTime checkedOutTime;

    @Column(name = "CREATED_BY")
    private Long createdBy;

    @Column(name = "CREATED")
    private LocalDateTime created;

    @Column(name = "MODIFIED_BY")
    private Long modifiedBy;

    @Column(name = "MODIFIED")
    private LocalDateTime modified;

    @Column(name = "VERSION", nullable = false)
    private Long version = 1L;

    @Column(name = "ACTIVATION", length = 100, nullable = false)
    private String activation;

    @Column(name = "PARAMS")
    private String params;

    @Column(name = "THN_AKADEMIK", length = 4)
    private String thnAkademik;

}
