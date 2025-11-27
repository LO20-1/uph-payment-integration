package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Inquiry Detail OCS entity class.
 */
@Getter
@Setter
@NoArgsConstructor
@Entity
@Table(name = "Inquiry_Detail_OCS")
@IdClass(InquiryDetailOcsId.class)
public class InquiryDetailOcs {

    @Id
    @Column(name = "Inquiry_ID", nullable = false, length = 30)
    private String inquiryId;

    @Id
    @Column(name = "Student_id", nullable = false, length = 15)
    private String studentId;

    @Id
    @Column(name = "KD_PIUT", nullable = false, length = 20)
    private String kdPiut;

    @Id
    @Column(name = "DUE_DATE", nullable = false)
    private LocalDateTime dueDate;

    @Column(name = "Piutang_Awal_Per_Item")
    private BigDecimal piutangAwalPerItem;

    @Column(name = "Payment_Per_Item")
    private BigDecimal paymentPerItem;

    @Column(name = "Piutang_AMT")
    private BigDecimal piutangAmt;
}
