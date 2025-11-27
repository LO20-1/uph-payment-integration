package valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface PaymentTrxReversalProjection {
    String getTrxSeqNumber();
    String getResponCode();
    String getCaId();
    String getChannelCode();
    String getAreaCode();
    LocalDateTime getPaymentDate();
    String getThnAkd();
    Integer getSemAkd();
    String getStudentId();
    BigDecimal getTrxAmount();
    Integer getStudentTypeId();
    String getNoSlip();
    String getNoPeserta();
    Integer getIdMstPmb2();
    BigDecimal getDisc();
    BigDecimal getDenda();
    LocalDateTime getDueDate();
    BigDecimal getFeeTrxProvider();
    BigDecimal getFeeTrxCa();
    BigDecimal getFeeBaseTotal();
    BigDecimal getFeeTrxToStudent();
    Integer getIdMstPmb2Next();
    String getNewNim();
    Integer getRecapLogId();
    LocalDateTime getValidationDate();
    LocalDateTime getCreditDate();
    String getTrxTypeId();
    String getEmplid();
}