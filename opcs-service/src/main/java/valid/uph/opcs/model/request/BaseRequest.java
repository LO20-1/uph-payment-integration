package valid.uph.opcs.model.request;

import java.io.Serializable;
import java.util.UUID;
import lombok.Data;

/**
 * Request class for Base Request.
 */
@Data
public abstract class BaseRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String requestId = UUID.randomUUID().toString();
}
