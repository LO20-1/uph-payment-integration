package valid.uph.payment.entity;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface CsxInquiryProjection {

    String getEmplid();

    String getCampusId();

    String getName();

    String getAcadCareer();

    String getIntakeYear();

    String getItemTerm();

    String getAccountNbr();

    LocalDateTime getDueDt();

    String getCurrentTerm();

    String getCurrentYear();

    String getAccountNbr1();

    BigDecimal getItemAmt();

    BigDecimal getAppliedAmt();

    BigDecimal getAccountBalance();

    BigDecimal getDueAmt();

    BigDecimal getItemAmt1();
}
