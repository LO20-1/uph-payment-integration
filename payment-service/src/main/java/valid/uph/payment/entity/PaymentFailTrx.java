package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * Payment Fail Transaction entity class.
 */
@Getter
@Setter
@Entity
@Builder
@AllArgsConstructor
@NoArgsConstructor
@Table(name = "Payment_Fail_Trx")
public class PaymentFailTrx {

    @Id
    @Column(name = "Trx_Seq_Number", nullable = false, length = 32)
    private String trxSeqNumber;

    @Column(name = "Respon_Code", length = 2)
    private String responCode;

    @Column(name = "CA_ID", length = 10)
    private String caId;

    @Column(name = "Channel_Code", length = 4)
    private String channelCode;

    @Column(name = "Area_Code", length = 3)
    private String areaCode;

    @Column(name = "Payment_Date", nullable = false)
    private LocalDateTime paymentDate;

    @Column(name = "Thn_Akd", length = 4)
    private String thnAkd;

    @Column(name = "Sem_Akd")
    private Long semAkd;

    @Column(name = "Student_Id", length = 15)
    private String studentId;

    @Column(name = "Trx_Amount")
    private BigDecimal trxAmount;

    @Column(name = "Student_Type_Id")
    private Long studentTypeId;

    @Column(name = "NO_SLIP", length = 10)
    private String noSlip;

    @Column(name = "No_Peserta", length = 15)
    private String noPeserta;

    @Column(name = "ID_MST_PMB2")
    private Integer idMstPmb2;

    @Column(name = "DISC")
    private BigDecimal disc;

    @Column(name = "DENDA")
    private BigDecimal denda;

    @Column(name = "Due_Date")
    private LocalDateTime dueDate;

    @Column(name = "Fee_Trx_Provider")
    private BigDecimal feeTrxProvider;

    @Column(name = "Fee_Trx_CA")
    private BigDecimal feeTrxCa;

    @Column(name = "Fee_Base_Total")
    private BigDecimal feeBaseTotal;

    @Column(name = "Fee_Trx_Tostudent")
    private BigDecimal feeTrxToStudent;

    @Column(name = "ID_MST_PMB2_Next")
    private Integer idMstPmb2Next;

    @Column(name = "NewNIM", length = 15)
    private String newNim;

    @Column(name = "Trx_Type_ID", length = 3)
    private String trxTypeId;

    @Column(name = "emplid", length = 20)
    private String emplid;

    @Column(name = "Inquiry_ID")
    private String inquiryId;
}
