package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.Data;

/**
 * Request class for creating PsUNimHistory.
 */
@Data
public class NimHistoryRequest extends BaseRequest {

    @NotNull
    @Size(min = 1, max = 5)
    private String businessUnit;

    @NotNull
    @Size(min = 1, max = 11)
    private String firstEmplid;

    @NotNull
    @Size(min = 1, max = 11)
    private String nbrid;

    @NotNull
    @Size(min = 1, max = 11)
    private String prevEmplid;

    @NotNull
    @Size(min = 1, max = 11)
    private String currentEmplid;

    @NotNull
    @Size(min = 1, max = 16)
    private String campusId;
}
