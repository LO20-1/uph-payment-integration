package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.payment.entity.AdmissionProjection;

/**
 * DTO for AdmissionFormDto entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class AdmissionFormDto {
    private String studentId;
    private String noReg;
    private String firstName;
    private String middleName;
    private String lastName;
    private String noForm;
    private String institution;
    private String acadCareer;
    private Long payment;
    private Long paymentBy;
    private LocalDateTime paymentDate;
    private BigDecimal amount;
    private Long block;
    private LocalDateTime reversalDate;
    private BigDecimal hargaForm;
    private String admitTerm;

    public AdmissionFormDto(AdmissionProjection projection) {
        this.studentId = projection.getStudentId();
        this.noReg = projection.getNoReg();
        this.firstName = projection.getFirstName();
        this.middleName = projection.getMiddleName();
        this.lastName = projection.getLastName();
        this.noForm = projection.getNoForm();
        this.institution = projection.getInstitution();
        this.acadCareer = projection.getAcadCareer();
        this.payment = projection.getPayment();
        this.paymentBy = projection.getPaymentBy();
        this.paymentDate = projection.getPaymentDate();
        this.amount = projection.getAmount();
        this.block = projection.getBlock();
        this.reversalDate = projection.getReversalDate();
        this.hargaForm = projection.getHargaForm();
        this.admitTerm = projection.getAdmitTerm();
    }

}



