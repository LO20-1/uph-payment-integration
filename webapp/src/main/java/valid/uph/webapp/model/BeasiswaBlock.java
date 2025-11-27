package valid.uph.webapp.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "beasiswa_block")
@Getter
@Setter
@NoArgsConstructor
public class BeasiswaBlock {

    @Id
    @Column(name = "student_id")
    private String studentId;

    @Column(name = "Block_Start_Date")
    private LocalDateTime blockStartDate;

    @Column(name = "Block_End_Date")
    private LocalDateTime blockEndDate;
}
