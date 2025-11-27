package valid.uph.webapp.model.record;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

public record RecapSybRecord(
    LocalTime trxTime,
    LocalDate trxDate,
    String caId,
    String productCode,
    String studentId,
    String nama,
    BigDecimal trxAmount,
    BigDecimal adminAmount,
    String trxSeqNumber,
    String channelCode
) {}