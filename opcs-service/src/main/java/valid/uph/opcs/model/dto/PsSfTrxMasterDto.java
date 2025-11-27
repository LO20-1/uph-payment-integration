package valid.uph.opcs.model.dto;

import java.io.Serializable;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO class for PS_U_SF_TRX_MASTER.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfTrxMasterDto implements Serializable {
    private String transactionId;

    private String businessUnit;

    private String acadCareer;

    private String acadProg;

    private String emplId;

    private String name;

    private String emailAddr;

    private String caId;

    private Long paymentChannel;

    private String paymentMethodCategory;

    private String paymentMethodId;

    private String categoryCd2;

    private LocalDateTime datetimeCreated;
}
