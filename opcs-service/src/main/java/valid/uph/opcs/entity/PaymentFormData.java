package valid.uph.opcs.entity;

import jakarta.persistence.ColumnResult;
import jakarta.persistence.ConstructorResult;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.SqlResultSetMapping;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.RequiredArgsConstructor;

/**
 * Payment Data Form entity class.
 */
@Entity
@Getter
@RequiredArgsConstructor
@SqlResultSetMapping(
    name = "PaymentFormDataMapping",
    classes = @ConstructorResult(
        targetClass = PaymentFormData.class,
        columns = {
            @ColumnResult(name = "STUDENT_ID", type = String.class),
            @ColumnResult(name = "NO_REG", type = String.class),
            @ColumnResult(name = "FIRST_NAME", type = String.class),
            @ColumnResult(name = "MIDDLE_NAME", type = String.class),
            @ColumnResult(name = "LAST_NAME", type = String.class),
            @ColumnResult(name = "NO_FORM", type = String.class),
            @ColumnResult(name = "INSTITUTION", type = String.class),
            @ColumnResult(name = "ACAD_CAREER", type = String.class),
            @ColumnResult(name = "PAYMENT", type = Long.class),
            @ColumnResult(name = "PAYMENT_BY", type = Long.class),
            @ColumnResult(name = "PAYMENTDATE", type = LocalDateTime.class),
            @ColumnResult(name = "AMOUNT", type = BigDecimal.class),
            @ColumnResult(name = "BLOCK", type = Long.class),
            @ColumnResult(name = "REVERSALDATE", type = LocalDateTime.class),
            @ColumnResult(name = "VALUE_1", type = String.class),
            @ColumnResult(name = "PREFIX_FORM", type = String.class),
            @ColumnResult(name = "RESET_CTR_FLAG", type = Long.class),
            @ColumnResult(name = "LAST_CTR_NUMBER", type = Long.class),
            @ColumnResult(name = "LAST_CTR_RST_DT", type = LocalDateTime.class),
            @ColumnResult(name = "BEGIN_EFF_DT", type = LocalDateTime.class),
            @ColumnResult(name = "END_EFF_DT", type = LocalDateTime.class),
            @ColumnResult(name = "FORM_UNUSED", type = Long.class),
            @ColumnResult(name = "FORM_UNUSED_ID", type = Long.class),
            @ColumnResult(name = "ID", type = Long.class),
            @ColumnResult(name = "ADMIT_TERM", type = String.class),
            @ColumnResult(name = "THN_AKADEMIK", type = String.class)
        }
    )
)
public class PaymentFormData {

    private String identity;
    private String studentId;
    @Id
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
