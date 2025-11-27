package valid.uph.webapp.model;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "Reconsile_Result")
@Setter
@Getter
public class ReconsileResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private Integer batchId;

    @Column(name = "status", length = 25)
    private String status;

    @Column(name = "transaction_ref", length = 50)
    private String transactionRef;

    @Column(name = "transaction_date")
    private LocalDate transactionDate;

    @Column(name = "transaction_time")
    private LocalTime transactionTime;

    @Column(name = "student_id", length = 15)
    private String studentId;

    @Column(name = "epayment_amount")
    private BigDecimal epaymentAmount;

    @Column(name = "bank_amount")
    private BigDecimal bankAmount;

    @Column(name = "syb_amount")
    private BigDecimal sybAmount;

    @Column(name = "validation_date")
    private LocalDate validationDate;

    @Column(name = "reversal", length = 10)
    private String reversal;
}