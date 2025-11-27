package valid.uph.payment.model.properties;

import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class StudentCreditProperties {
    protected String studentId;
    protected String caId;
    protected String channelCode;
    protected LocalDateTime inquiryDate;
    protected String emplidParse;
    protected String institution;
    protected String acadProg;
    protected String trxTypeId;
    protected String inquiryId;
}
