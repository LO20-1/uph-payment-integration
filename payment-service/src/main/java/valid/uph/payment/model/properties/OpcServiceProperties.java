package valid.uph.payment.model.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Component
@ConfigurationProperties(prefix = "opcs")
public class OpcServiceProperties {
    private String opcsUrl;

    private String paymentUrl;

    public String getOpcsUrl() {
        return opcsUrl;
    }

    public void setOpcsUrl(String opcsUrl) {
        this.opcsUrl = opcsUrl;
    }

    public String getPaymentUrl() {
        return paymentUrl;
    }

    public void setPaymentUrl(String paymentUrl) {
        this.paymentUrl = paymentUrl;
    }
}
