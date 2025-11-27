package valid.uph.payment.entity;

import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import lombok.Setter;

/**
 * Composite key class for ChannelMaster entity.
 */
@Getter
@Setter
@EqualsAndHashCode
public class ChannelMasterId implements Serializable {

    private String channelCode;
    private LocalDateTime beginEffectiveDate;
    private LocalDateTime endEffectiveDate;
}
