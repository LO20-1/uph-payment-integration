package valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest;

import java.io.Serializable;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.LocalTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class UspPePrequestMessage implements Serializable{
    private static final long serialVersionUID = 1L; // Required for serialization

    private String studentId;
    private String nama;
	private String caId;
    private String channelCode;
	private BigDecimal trxAmount;
    private BigDecimal admin;
    private String trxSeqNumber;
    private LocalDate tanggalBayar;
    private LocalTime waktuBayar;
	private LocalDateTime transactionDateTime;
    private String pemanggil;
    private int retryCount;
    private String action;
}
