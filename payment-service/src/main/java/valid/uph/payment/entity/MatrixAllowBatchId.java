package valid.uph.payment.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Composite primary key class for MatrixAllowBatch.
 */
@Data
public class MatrixAllowBatchId implements Serializable {

    private String caId;
    private String channelCode;
    private LocalDateTime beginEffectiveDate;
    private LocalDateTime endEffectiveDate;
}
