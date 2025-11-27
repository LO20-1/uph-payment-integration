package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO class for PaymentFormData.
 */
@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentFormDataDto {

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
    private String hargaForm;
    private String prefixForm;
    private Long resetCtrFlag;
    private Long lastCtrNumber;
    private LocalDateTime lastCtrRstDt;
    private LocalDateTime beginEffDt;
    private LocalDateTime endEffDt;
    private Long formUnused;
    private Long formUnusedId;
    private Long id;
    private String admitTerm;
    private String thnAkademik;

}
