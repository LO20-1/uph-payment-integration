package valid.uph.webapp.config.properties;

import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

import lombok.Getter;
import lombok.Setter;

@Component
@ConfigurationProperties(prefix = "payment")
@Setter
@Getter
public class PaymentServiceProperties {
    private String baseUrl;
    private String restFrameworkVersion;
    private String xApiKey;
}
