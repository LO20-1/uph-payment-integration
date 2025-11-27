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
 * Payment Transaction entity class.
 */
@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "Payment_Trx")
public class PaymentTrx {

    @Id
    @Column(name = "Trx_Seq_Number", nullable = false, length = 32
        , columnDefinition = "varchar(32) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String trxSeqNumber;

    @Column(name = "Respon_Code", length = 2
        , columnDefinition = "varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String responCode;

    @Column(name = "CA_ID", length = 10
        , columnDefinition = "varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String caId;

    @Column(name = "Channel_Code", length = 4
        , columnDefinition = "varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String channelCode;

    @Column(name = "Area_Code", length = 3
        , columnDefinition = "varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String areaCode;

    @Column(name = "Payment_Date", nullable = false)
    private LocalDateTime paymentDate;

    @Column(name = "Thn_Akd", length = 4
        , columnDefinition = "varchar(4) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String thnAkd;

    @Column(name = "Sem_Akd")
    private Long semAkd;

    @Column(name = "Student_Id", length = 15
        , columnDefinition = "varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String studentId;

    @Column(name = "Trx_Amount", columnDefinition = "money")
    private BigDecimal trxAmount;

    @Column(name = "Student_Type_Id")
    private Long studentTypeId;

    @Column(name = "NO_SLIP", length = 15
        , columnDefinition = "varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String noSlip;

    @Column(name = "No_Peserta", length = 15
        , columnDefinition = "varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String noPeserta;

    @Column(name = "ID_MST_PMB2")
    private Integer idMstPmb2;

    @Column(name = "DISC", columnDefinition = "money")
    private BigDecimal disc;

    @Column(name = "DENDA", columnDefinition = "money")
    private BigDecimal denda;

    @Column(name = "Due_Date")
    private LocalDateTime dueDate;

    @Column(name = "Fee_Trx_Provider", columnDefinition = "money")
    private BigDecimal feeTrxProvider;

    @Column(name = "Fee_Trx_CA", columnDefinition = "money")
    private BigDecimal feeTrxCA;

    @Column(name = "Fee_Base_Total", columnDefinition = "money")
    private BigDecimal feeBaseTotal;

    @Column(name = "Fee_Trx_Tostudent", columnDefinition = "money")
    private BigDecimal feeTrxToStudent;

    @Column(name = "ID_MST_PMB2_Next")
    private Integer idMstPmb2Next;

    @Column(name = "NewNIM", length = 15
        , columnDefinition = "varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String newNim;

    @Column(name = "Trx_Type_ID", length = 3
        , columnDefinition = "varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String trxTypeId;

    @Column(name = "emplid", length = 20
        , columnDefinition = "varchar(20) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String emplid;

    @Column(name = "Inquiry_ID")
    private String inquiryId;
}
