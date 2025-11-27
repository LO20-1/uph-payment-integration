package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * Inquiry Log entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Inquiry_Log")
public class InquiryLog {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "Inquiry_log_id", nullable = false)
    private Long inquiryLogId;

    @NotNull
    @Size(max = 15)
    @Column(name = "Student_Id", nullable = false, length = 15
        , columnDefinition = "varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String studentId;

    @Column(name = "Inquiry_Id", nullable = true, length = 30)
    private String inquiryId;

    @Size(max = 50)
    @Column(name = "Event_Name"
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String eventName;

    @NotNull
    @Column(name = "Time_Event", nullable = false)
    private LocalDateTime timeEvent;
}
