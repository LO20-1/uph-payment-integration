package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

/**
 * Struk Layout Master entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Struk_Layout_Master")
public class StrukLayoutMaster {

    @Id
    @Column(name = "Struk_Layout_ID", nullable = false)
    private Byte strukLayoutId;

    @Id
    @Column(name = "Row_No", nullable = false)
    private Byte rowNo;

    @Id
    @Column(name = "KD_PIUT", length = 6, nullable = false)
    private String kdPiut;

    @Column(name = "Desc_Row", length = 30)
    private String descRow;

    @Id
    @Column(name = "Begin_Effective_Date", nullable = false)
    private LocalDateTime beginEffectiveDate;

    @Id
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
