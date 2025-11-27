package valid.uph.opcs.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.opcs.entity.SuspectProjection;

/**
 * DTO for PS_U_WP_SUSPECT entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class SuspectDto {

    private Long rown;

    private String institution;

    private String caId;

    private String emplid;

    private String transactionId;

    private String sessionId;

    private String paymentChannel;

    private String channelId;

    private String ucaId;

    public SuspectDto(SuspectProjection projection) {
        this.rown = projection.getRown();
        this.institution = projection.getInstitution();
        this.caId = projection.getCaId();
        this.emplid = projection.getEmplid();
        this.transactionId = projection.getTransactionId();
        this.sessionId = projection.getSessionId();
        this.paymentChannel = projection.getPaymentChannel();
        this.channelId = projection.getChannelId();
        this.ucaId = projection.getUcaId();
    }
}
