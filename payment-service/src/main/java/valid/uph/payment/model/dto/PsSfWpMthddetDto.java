package valid.uph.payment.model.dto;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO class for PS_U_SF_WP_MTHDDET.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfWpMthddetDto implements Serializable {

    private String paymentMethodId;

    private LocalDateTime effectiveDate;

    private String effectiveStatus;

    private BigDecimal mdrRate;

    private BigDecimal sfFeeAmount;

    private LocalDateTime institutionActivationDate;

    private LocalDateTime institutionExpirationDate;

    private String chargeFeeAmount;

    private String bankIssuer;

    private String caId;

    private LocalDateTime lastUpdateDateTime;

    private String lastUpdateOperatorId;
}
