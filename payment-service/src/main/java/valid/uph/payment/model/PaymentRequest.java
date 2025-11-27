package valid.uph.payment.model;

import jakarta.persistence.*;
import lombok.*;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;
import java.time.LocalDateTime;
import java.util.UUID;

@Entity
@Table(name = "payment_request")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PaymentRequest {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) 
    @Column(name = "id", updatable = false, nullable = false)
    private UUID id;

    @Column(name = "student_id", nullable = false, length = 20)
    private String studentId;

    @Column(name = "nama", nullable = false, length = 255)
    private String nama;

    @Column(name = "trx_amount", nullable = false)
    private BigDecimal trxAmount;

    @Column(name = "admin", nullable = false)
    private BigDecimal admin;

    @Column(name = "trx_seq_number", nullable = false, length = 50)
    private String trxSeqNumber;

    @Column(name = "tgl_bayar", nullable = false)
    private LocalDate tglBayar;

    @Column(name = "jam_bayar", nullable = false)
    private LocalTime jamBayar;

    @Column(name = "ca_id", nullable = false, length = 20)
    private String caId;

    @Column(name = "channel_code", nullable = false, length = 20)
    private String channelCode;

    @Column(name = "pemanggil", nullable = false, length = 100)
    private String pemanggil;

    @Column(name = "created_at", nullable = false)
    private LocalDateTime createdAt = LocalDateTime.now();
}

