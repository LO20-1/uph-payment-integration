package valid.uph.payment.entity;

import java.time.LocalDateTime;

public interface InquiryTimeProjection {
    String getInquiryId();

    LocalDateTime getLastSccRowAddDttm();
}
