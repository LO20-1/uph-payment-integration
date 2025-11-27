package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDateTime;
import lombok.Data;

/**
 * Request class for PS_U_SF_TRX_MASTER.
 */
@Data
public class TrxMasterRequest extends BaseRequest {

    @NotBlank
    private String transactionId;

    @NotBlank
    private String businessUnit;

    @NotBlank
    private String acadCareer;

    @NotBlank
    private String acadProg;

    @NotBlank
    private String emplId;

    @NotBlank
    private String name;

    @NotBlank
    private String emailAddr;

    @NotBlank
    private String caId;

    @NotBlank
    private Long paymentChannel;

    @NotBlank
    private String paymentMethodCategory;

    @NotBlank
    private String paymentMethodId;

    @NotBlank
    private String categoryCd2;

    @NotBlank
    private LocalDateTime datetimeCreated;
}
