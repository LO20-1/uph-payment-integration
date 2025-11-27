package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * Blok Kd Piutang entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Blok_Kd_Piutang")
public class BlokKdPiutang {

    @Id
    @Column(name = "kd_piut", length = 30)
    private String kdPiut;
}
