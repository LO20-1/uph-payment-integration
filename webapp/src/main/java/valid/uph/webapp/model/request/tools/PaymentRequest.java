package valid.uph.webapp.model.request.tools;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Payment Request Class.
 */
@EqualsAndHashCode(callSuper = true)
@Data
public class PaymentRequest extends BaseRequest {

    private String studentId;
    private String nama;
    private BigDecimal trxAmount;
    private BigDecimal admin;
    private String trxSeqNumber;
    private LocalDate tglBayar;
    private LocalTime jamBayar;
    private String caId;
    private String channelCode;
    private String pemanggil = "Provider";
}
