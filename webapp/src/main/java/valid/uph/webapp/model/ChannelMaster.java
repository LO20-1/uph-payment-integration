package valid.uph.webapp.model;


import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;
import java.time.LocalDate;

@Entity
@Table(name = "Channel_Master")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class ChannelMaster {

    @Id
    @Column(name = "Channel_Code")
    private String channelCode;

    @Column(name = "Channel_Name")
    private String channelName;

    @Column(name = "Begin_Effective_Date")
    private LocalDate beginEffectiveDate;

    @Column(name = "End_Effective_Date")
    private LocalDate endEffectiveDate;

    @Column(name = "Input_By")
    private String inputBy;

    @Column(name = "Input_Date")
    private LocalDateTime inputDate;

    @Column(name = "Update_By")
    private String updateBy;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;
}
