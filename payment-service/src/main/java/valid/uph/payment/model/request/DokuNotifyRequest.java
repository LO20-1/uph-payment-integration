package valid.uph.payment.model.request;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;
import lombok.EqualsAndHashCode;

/**
 * Doku Notify Request Class.
 */
@Data
@EqualsAndHashCode(callSuper = true)
public class DokuNotifyRequest extends BaseRequest {

    @JsonProperty("TRANSIDMERCHANT")
    private String transIdMerchant;

    @JsonProperty("AMOUNT")
    private String amount;

    @JsonProperty("WORDS")
    private String words;

    @JsonProperty("RESULTMSG")
    private String resultMsg;

    @JsonProperty("VERIFYSTATUS")
    private String verifyStatus;

    @JsonProperty("RESPONSECODE")
    private String respondCode;

    @JsonProperty("APPROVALCODE")
    private String approvalCode;

    @JsonProperty("PAYMENTCHANNEL")
    private String paymentChannel;

    @JsonProperty("PAYMENTCODE")
    private String paymentCode;

    @JsonProperty("SESSIONID")
    private String sessionId;

    @JsonProperty("BANK")
    private String bank;

    @JsonProperty("MCN")
    private String mcn;

    @JsonProperty("PAYMENTDATETIME")
    private String paymentDateTime;

    @JsonProperty("VERIFYID")
    private String verifyId;

    @JsonProperty("VERIFYSCORE")
    private String verifyScore;

    @JsonProperty("STATUSTYPE")
    private String statusType;

    @JsonProperty("RETRY")
    private int retry;

    public boolean isAllFieldsNull() {
        return transIdMerchant == null &&
            amount == null &&
            words == null &&
            resultMsg == null &&
            verifyStatus == null &&
            respondCode == null &&
            approvalCode == null &&
            paymentChannel == null &&
            paymentCode == null &&
            sessionId == null &&
            bank == null &&
            mcn == null &&
            paymentDateTime == null &&
            verifyId == null &&
            verifyScore == null &&
            statusType == null &&
            retry == 0;
    }
}

