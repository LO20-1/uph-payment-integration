package valid.uph.opcs.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.opcs.entity.TransactionMasterProjection;

/**
 * DTO for PS_U_SF_TRX_MASTER and PS_U_SF_WP_MTHDMST entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class TransactionMasterDto {

    private String businessUnit;

    private String caId;

    private String emplid;

    private String paymentMethodCategory;

    private String paymentMethodId;

    private String categoryCd2;

    private String description;

    public TransactionMasterDto(TransactionMasterProjection projection) {
        this.businessUnit = projection.getBusinessUnit();
        this.caId = projection.getCaId();
        this.emplid = projection.getEmplid();
        this.paymentMethodCategory = projection.getPaymentMethodCategory();
        this.paymentMethodId = projection.getPaymentMethodId();
        this.categoryCd2 = projection.getCategoryCd2();
        this.description = projection.getDescription();
    }
}
