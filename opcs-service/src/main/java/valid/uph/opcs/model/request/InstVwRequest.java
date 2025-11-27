package valid.uph.opcs.model.request;

import lombok.Data;

/**
 * Request class for instvw.
 */
@Data
public class InstVwRequest extends BaseRequest {

    private String institution;

    private String descrformal;
}
