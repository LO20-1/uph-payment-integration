//package valid.uph.opcs.entity;
//
//import jakarta.persistence.Column;
//import jakarta.persistence.Entity;
//import jakarta.persistence.IdClass;
//import jakarta.persistence.Table;
//import lombok.Getter;
//import lombok.Setter;
//import org.springframework.data.annotation.Id;
//import valid.uph.opcs.entity.id.WpMethodMasterId;
//
///**
// * PS_U_SF_WP_MTHDMST entity class.
// */
//@Getter
//@Setter
//@Entity
//@IdClass(WpMethodMasterId.class)
//@Table(name = "PS_U_SF_WP_MTHDMST", schema = "SYSADM")
//public class PsSfWpMthdMst {
//
//    @Id
//    @Column(name = "INSTITUTION", nullable = false, length = 5)
//    private String institution;
//
//    @Id
//    @Column(name = "CA_ID", nullable = false, length = 10)
//    private String caId;
//
//    @Id
//    @Column(name = "U_PAYMENT_CHANNEL", nullable = false)
//    private Long paymentChannel;
//
//    @Id
//    @Column(name = "U_PAYMTHD_CATEGORY", nullable = false, length = 4)
//    private String paymentMethodCategory;
//
//    @Id
//    @Column(name = "U_INTERMEDIARY_CD", nullable = false, length = 4)
//    private String intermediaryCode;
//
//    @Id
//    @Column(name = "U_PAYMTHD_ID", nullable = false, length = 10)
//    private String paymentMethodId;
//
//    @Column(name = "DESCR100", nullable = false, length = 100)
//    private String description;
//
//    @Column(name = "U_TRANSACTIONTYPE", nullable = false, length = 1)
//    private String transactionType;
//
//    @Column(name = "U_INST_ACQUIRER", nullable = false, length = 4)
//    private String institutionAcquirer;
//
//    @Column(name = "U_PROMOID", nullable = false, length = 4)
//    private String promoId;
//
//    @Column(name = "U_TENOR", nullable = false, length = 3)
//    private String tenor;
//
//}
