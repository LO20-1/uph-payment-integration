package valid.uph.webapp.model.record;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public record RecapBankRecord (
   Long noUrut,
   String studentId,
   BigDecimal trxAmount,
   LocalDateTime trxDatetime,
   String trxSeqNum
) {}

