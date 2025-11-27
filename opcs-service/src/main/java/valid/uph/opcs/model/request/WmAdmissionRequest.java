package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDate;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * DTO for creating an existing WmAdmission entity.
 */
@Data
public class WmAdmissionRequest extends BaseRequest {

    private Long id;

    @NotNull(message = "OAccess cannot be null")
    private Long oaccess = 0L;

    private String subject;

    private String alias;

    private String emplid;

    private String noReg;

    private String email;

    private String password;

    @NotNull(message = "Block cannot be null")
    private Long block = 0L;

    private LocalDate lastViewDate;

    private LocalDate lastVisitDate;

    private String firstName;

    private String middleName;

    private String lastName;

    private String phone;

    private String mobile;

    private String extOrgId;

    private String schoolName;

    private String proprietorship;

    private String citizenship;

    private String institution;

    @NotBlank(message = "AcadCareer cannot be blank")
    private String acadCareer;

    @NotBlank(message = "AcadProg cannot be blank")
    private String acadProg;

    @NotBlank(message = "AdmitTerm cannot be blank")
    private String admitTerm;

    @NotBlank(message = "AidYear cannot be blank")
    private String aidYear;

    @NotBlank(message = "ApplFeeType cannot be blank")
    private String applFeeType;

    @NotBlank(message = "BasisAdmitCode cannot be blank")
    private String basisAdmitCode;

    private Long batchId;

    @NotNull(message = "TestEnglish cannot be null")
    private Long testEnglish = 0L;

    private String emailReset;

    @NotNull(message = "Payment cannot be null")
    private Long payment = 0L;

    private String noForm;

    private Long paymentBy = 0L;

    private LocalDate paymentDate;

    @NotNull(message = "Amount cannot be null")
    private Long amount = 0L;

    private String transactionNo;

    private LocalDate reversalDate;

    private String content;

    @NotNull(message = "Confirm cannot be null")
    private Long confirm = 0L;

    private LocalDate confirmDate;

    private Long confirmUphBy;

    private LocalDate confirmUphDate;

    @NotNull(message = "ValidateMmLog cannot be null")
    private Long validateMmLog = 0L;

    private Long validateMmBy;

    private LocalDate validateMmDate;

    @NotNull(message = "UTransferred cannot be null")
    private Long transferred = 0L;

    @NotNull(message = "TransferGroup cannot be null")
    private Long transferGroup = 0L;

    @NotNull(message = "PromoId cannot be null")
    private Long promoId = 0L;

    private String commentary;

    private String language;

    @NotNull(message = "State cannot be null")
    private Long state = 0L;

    @NotNull(message = "Ordering cannot be null")
    private Long ordering = 0L;

    @NotNull(message = "Catid cannot be null")
    private Long catid = 0L;

    @NotNull(message = "Featured cannot be null")
    private Long featured = 0L;

    @NotNull(message = "CheckedOut cannot be null")
    private Long checkedOut = 0L;

    private LocalDateTime checkedOutTime;

    private Long createdBy;

    private LocalDateTime created;

    private Long modifiedBy;

    private LocalDateTime modified;

    @NotNull(message = "Version cannot be null")
    private Long version = 1L;

    @NotBlank(message = "Activation cannot be blank")
    private String activation;

    private String params;

    private String thnAkademik;

}
