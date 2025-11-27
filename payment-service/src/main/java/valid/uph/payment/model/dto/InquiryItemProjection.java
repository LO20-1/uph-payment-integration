package valid.uph.payment.model.dto;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public interface InquiryItemProjection {

    String getEmplid();

    String getCampusId();

    String getName();

    String getAcadCareer();

    String getAcadYear();

    String getAcadYearCl();

    String getItemType();

    String getItemNbr();

    String getDescr();

    String getKeyword1();

    String getKeyword2();

    String getKeyword3();

    BigDecimal getUsfFaAmt();

    LocalDateTime getDueDt();

    LocalDateTime getSccRowAddDttm();
}