package valid.uph.opcs.model.request;

import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Data;

/**
 * Request class for wm sequence failed.
 */
@Data
@Builder
public class WmFormSequenceFailedRequest extends BaseRequest {

    private Long id;

    private Long lastVal;

    private LocalDateTime created;
}
