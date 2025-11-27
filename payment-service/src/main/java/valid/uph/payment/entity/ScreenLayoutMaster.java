package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * Screen Layout Master entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Screen_Layout_Master")
@IdClass(ScreenLayoutMasterId.class)
public class ScreenLayoutMaster {

    @Id
    @Column(name = "Screen_Layout_ID", nullable = false)
    private Short screenLayoutId;

    @Id
    @Column(name = "Row_No", nullable = false)
    private Short rowNo;

    @Id
    @Column(name = "KD_PIUT", nullable = false, length = 6)
    private String kdPiut;

    @Column(name = "Desc_Row", length = 30)
    private String descRow;

    @Column(name = "Begin_Effective_Date", nullable = false)
    private LocalDateTime beginEffectiveDate;

    @Column(name = "End_Effective_Date", nullable = false)
    private LocalDateTime endEffectiveDate;

    @Column(name = "Input_By", length = 30)
    private String inputBy;

    @Column(name = "Input_Date")
    private LocalDateTime inputDate;

    @Column(name = "Update_By", length = 30)
    private String updateBy;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;
}
