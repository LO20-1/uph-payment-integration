package valid.uph.webapp.model.request.tools;

import java.io.Serializable;
import java.util.UUID;
import lombok.Data;

/**
 * Base Request Class.
 */
@Data
public class BaseRequest implements Serializable {
    private static final long serialVersionUID = 1L;

    private final String requestId = UUID.randomUUID().toString();
}
