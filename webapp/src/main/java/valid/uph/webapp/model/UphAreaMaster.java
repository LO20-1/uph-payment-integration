package valid.uph.webapp.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "uph_area_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class UphAreaMaster {

    @Id
    @Column(name = "Area_Code")
    private String areaCode;

    @Column(name = "Area_Name")
    private String areaName;

    @Column(name = "Begin_Effective_Date")
    private LocalDateTime beginEffectiveDate;

    @Column(name = "End_Effective_Date")
    private LocalDateTime endEffectiveDate;

    @Column(name = "Institution")
    private String institution;

    @Column(name = "Input_By")
    private String inputBy;

    @Column(name = "Input_Date")
    private LocalDateTime inputDate;

    @Column(name = "Update_By")
    private String updateBy;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;
}