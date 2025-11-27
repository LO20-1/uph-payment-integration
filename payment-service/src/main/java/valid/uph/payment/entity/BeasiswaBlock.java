package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * Beasiswa Block entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Beasiswa_Block")
public class BeasiswaBlock {

    @Id
    @Column(name = "student_id", nullable = false, length = 30)
    private String studentId;

    @Column(name = "Block_Start_Date")
    private LocalDateTime blockStartDate;

    @Column(name = "Block_End_Date")
    private LocalDateTime blockEndDate;
}
