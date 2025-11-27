package valid.uph.webapp.model.dto;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Objects;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class ReconsileResultDto {   
    LocalTime trxTime;
    LocalDate trxDate;
    String caId;
    String productCode;
    String studentId;
    String nama;
    BigDecimal trxAmount;
    BigDecimal adminAmount;
    String trxSeqNumber;
    String channelCode;
    Boolean doReconsile;

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof ReconsileResultDto)) return false;
        ReconsileResultDto that = (ReconsileResultDto) o;
        return Objects.equals(trxTime, that.trxTime) &&
            Objects.equals(trxDate, that.trxDate) &&
            Objects.equals(caId, that.caId) &&
            Objects.equals(productCode, that.productCode) &&
            Objects.equals(studentId, that.studentId) &&
            Objects.equals(nama, that.nama) &&
            Objects.equals(trxAmount, that.trxAmount) &&
            Objects.equals(adminAmount, that.adminAmount) &&
            Objects.equals(trxSeqNumber, that.trxSeqNumber) &&
            Objects.equals(channelCode, that.channelCode) &&
            Objects.equals(doReconsile, that.doReconsile);
    }

    @Override
    public int hashCode() {
        return Objects.hash(trxTime, trxDate, caId, productCode, studentId, nama,
            trxAmount, adminAmount, trxSeqNumber, channelCode, doReconsile);
    }
}
