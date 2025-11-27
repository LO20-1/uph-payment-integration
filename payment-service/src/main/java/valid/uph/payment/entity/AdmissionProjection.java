package valid.uph.payment.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface AdmissionProjection {
    String getStudentId();

    String getNoReg();

    String getFirstName();

    String getMiddleName();

    String getLastName();

    String getNoForm();

    String getInstitution();

    String getAcadCareer();

    Long getPayment();

    Long getPaymentBy();

    LocalDateTime getPaymentDate();

    BigDecimal getAmount();

    Long getBlock();

    LocalDateTime getReversalDate();

    BigDecimal getHargaForm();

    String getAdmitTerm();
}

