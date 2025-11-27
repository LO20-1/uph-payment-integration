package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import valid.uph.opcs.entity.id.PsSfWpMthdDetId;

/**
 * PS_U_SF_WP_MTHDDET entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_SF_WP_MTHDDET", schema = "SYSADM")
@IdClass(PsSfWpMthdDetId.class)
public class PsSfWpMthddet {

    @Id
    @Column(name = "U_PAYMTHD_ID", nullable = false, length = 10)
    private String paymentMethodId;

    @Id
    @Column(name = "EFFDT", nullable = false)
    private LocalDateTime effectiveDate;

    @Column(name = "EFF_STATUS", nullable = false, length = 1)
    private String effectiveStatus;

    @Column(name = "U_MDR_RATE", nullable = false, precision = 8, scale = 5)
    private BigDecimal mdrRate;

    @Column(name = "U_SF_FEE_AMOUNT", nullable = false, precision = 17, scale = 0)
    private BigDecimal sfFeeAmount;

    @Column(name = "U_INST_ACT_DTTM")
    private LocalDateTime institutionActivationDate;

    @Column(name = "U_INST_EXPR_DTTM")
    private LocalDateTime institutionExpirationDate;

    @Column(name = "U_CHARGE_FEE_AMT", nullable = false, length = 1)
    private String chargeFeeAmount;

    @Column(name = "U_BANK_ISSUER", nullable = false, length = 100)
    private String bankIssuer;

    @Column(name = "U_CAID", nullable = false, length = 10)
    private String caId;

    @Column(name = "LASTUPDDTTM")
    private LocalDateTime lastUpdateDateTime;

    @Column(name = "LASTUPDOPRID", nullable = false, length = 30)
    private String lastUpdateOperatorId;

}
