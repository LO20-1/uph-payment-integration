package valid.uph.webapp.model.request.tools;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Inquiry Request Class.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class InquiryRequest extends BaseRequest {

    private String studentId;
    private String caId;
    private String channelCode;
}
