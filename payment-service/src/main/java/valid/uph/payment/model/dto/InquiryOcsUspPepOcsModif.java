package valid.uph.payment.model.dto;

import java.math.BigDecimal;

/**
 * DTO class for PaymentFormData.
 */
public interface InquiryOcsUspPepOcsModif {
    String getInquiryId();
    BigDecimal getTrxAmount();
    String getEmplId();
    String getCampusId();
    String getNama();
    String getJenjang();
    String getThnMasuk();
    BigDecimal getPiutangSem();
    BigDecimal getPiutangThn();
    String getThnAkd();
    Long getSemAkd();
    Integer getFlagUpdateKuota();
    String getAcadProg();
    String getStrm();
    String getInstitution();
}
