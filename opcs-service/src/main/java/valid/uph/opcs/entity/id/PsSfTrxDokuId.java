package valid.uph.opcs.entity.id;

import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for PS_U_SF_TRX_DOKU entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class PsSfTrxDokuId implements Serializable {

    private String transactionId;

    private LocalDateTime effectiveDate;

    private Long effectiveSequence;

    private String words;
}
