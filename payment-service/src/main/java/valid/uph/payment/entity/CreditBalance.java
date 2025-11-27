package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.math.BigDecimal;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
@Entity
@Table(name = "Credit_Balance")
@IdClass(CreditBalanceId.class)
public class CreditBalance {

    @Id
    @Column(name = "inquiry_id", nullable = false)
    private String inquiryId;

    @Id
    @Column(name = "kd_piut", nullable = false)
    private String kdPiut;

    @Id
    @Column(name = "saldo_piutang", nullable = false)
    private BigDecimal saldoPiutang;
}
