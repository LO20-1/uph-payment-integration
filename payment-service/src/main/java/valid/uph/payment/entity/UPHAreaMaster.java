package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * UPH Area Master entity class.
 */
@Getter
@Setter
@Entity
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Table(name = "UPH_Area_Master")
public class UPHAreaMaster {

    @Id
    @Column(name = "Area_Code", nullable = false, length = 3)
    private String areaCode;

    @Column(name = "Area_Name", length = 50)
    private String areaName;

    @Column(name = "Begin_Effective_Date", nullable = false)
    private LocalDateTime beginEffectiveDate;

    @Column(name = "End_Effective_Date", nullable = false)
    private LocalDateTime endEffectiveDate;

    @Column(name = "Institution", length = 5)
    private String institution;

    @Column(name = "Input_By", length = 30)
    private String inputBy;

    @Column(name = "Input_Date")
    private LocalDateTime inputDate;

    @Column(name = "Update_By", length = 30)
    private String updateBy;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;
}
