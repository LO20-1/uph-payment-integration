package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import java.math.BigDecimal;
import java.time.LocalDateTime;

/**
 * Inquiry Transaction entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Inquiry_Trx")
public class InquiryTrx {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Id", nullable = false, length = 15)
    private String id;

    @Column(name = "Student_Id", nullable = false, length = 15)
    private String studentId;

    @Column(name = "Respon_Code", length = 2)
    private String responCode;

    @Column(name = "CA_ID", length = 10)
    private String caId;

    @Column(name = "Channel_Code", length = 4)
    private String channelCode;

    @Column(name = "Area_Code", length = 3)
    private String areaCode;

    @Column(name = "Trx_Amount")
    private BigDecimal trxAmount;

    @Column(name = "Inquiry_Date", nullable = false)
    private LocalDateTime inquiryDate;

    @Column(name = "THN_AKD", length = 4)
    private String thnAkd;

    @Column(name = "SEM_AKD")
    private Long semAkd;

    @Column(name = "Trx_Type_ID", length = 3)
    private String trxTypeId;

    @Column(name = "EmplID", length = 20)
    private String emplId;
}
