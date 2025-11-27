package valid.uph.webapp.model.dto.projection;
import java.math.BigDecimal;
import java.time.LocalDate;

public interface ElapsedTransactionProjection {
    String getTrxSeqNumber();
    String getStudentId();
    String getEmplid();
    String getResponCode();
    String getCaId();
    String getChannel();
    String getAreaCode();
    LocalDate getPaymentDate();
    BigDecimal getTrxAmount();
    String getInquiryId();
    Integer getWaktuProsesInquiry();
    Integer getWaktuProsesWebService();
    Integer getTotalWaktuProses();
}

