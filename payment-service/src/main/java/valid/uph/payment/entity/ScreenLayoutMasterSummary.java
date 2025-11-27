package valid.uph.payment.entity;

import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

/**
 * ScreenLayoutMasterSummary entity class.
 */
@Getter
@Setter
@Entity
public class ScreenLayoutMasterSummary {

    @Id
    private Short rowNo;
    private String descRow;
    private BigDecimal trx;
}
