package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_WMFORMSEQUENCE_FAILED entity class.
 */
@Getter
@Setter
@Entity
@Builder
@Table(name = "PS_WMFORMSEQUENCE_FAILED", schema = "INTERFACE")
public class PsWmFormSequenceFailed {

    @Id
    @Column(name = "ID", nullable = false)
    private Long id;

    @Column(name = "LAST_VAL", nullable = false)
    private Long lastVal;

    @Column(name = "CREATED", nullable = false)
    private LocalDateTime created;
}
