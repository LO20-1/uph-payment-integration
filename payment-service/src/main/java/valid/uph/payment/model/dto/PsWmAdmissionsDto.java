package valid.uph.payment.model.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.payment.model.PsWmMasters;

/**
 * Data Transfer Object for PsWmAdmissions entity.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsWmAdmissionsDto {

    private Long id;
    private Long oaccess;
    private String subject;
    private String alias;
    private String emplid;
    private String noReg;
    private String email;
    private String password;
    private Long block;
    private LocalDateTime lastViewDate;
    private LocalDateTime lastVisitDate;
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
    private String acadCareer;
    private String acadProg;
    private String admitTerm;
    private String aidYear;
    private String applFeeType;
    private String basisAdmitCode;
    private Long batchId;
    private Long testEnglish;
    private String emailReset;
    private Long payment;
    private String noForm;
    private Long paymentBy;
    private LocalDateTime paymentDate;
    private Long amount;
    private String transactionNo;
    private LocalDateTime reversalDate;
    private String content;
    private Long confirm;
    private LocalDateTime confirmDate;
    private Long confirmUphBy;
    private LocalDateTime confirmUphDate;
    private Long validateMmLog;
    private Long validateMmBy;
    private LocalDateTime validateMmDate;
    private Long transferred;
    private Long transferGroup;
    private Long promoId;
    private String commentary;
    private String language;
    private Long state;
    private Long ordering;
    private Long catid;
    private Long featured;
    private Long checkedOut;
    private LocalDateTime checkedOutTime;
    private Long createdBy;
    private LocalDateTime created;
    private Long modifiedBy;
    private LocalDateTime modified;
    private Long version;
    private String activation;
    private String params;
    private String thnAkademik;
    private PsWmMasters wmMasters;

}
