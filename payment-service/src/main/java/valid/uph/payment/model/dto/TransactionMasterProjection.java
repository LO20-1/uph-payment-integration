package valid.uph.payment.model.dto;

public interface TransactionMasterProjection {

    String getBusinessUnit();

    String getCaId();

    String getEmplid();

    String getPaymentMethodCategory();

    String getPaymentMethodId();

    String getCategoryCd2();

    String getDescription();
}