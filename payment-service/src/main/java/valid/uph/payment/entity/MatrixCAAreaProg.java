package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * Matrix CA Area Program entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Matrix_CA_Area_Prog")
public class MatrixCAAreaProg {

    @Id
    @Column(name = "CA_ID", nullable = false, length = 10)
    private String caId;

    @Column(name = "Area_Code", nullable = false, length = 3)
    private String areaCode;

    @Column(name = "Acad_Prog", nullable = false, length = 15)
    private String acadProg;

    @Column(name = "Sofi_Code", length = 15)
    private String sofiCode;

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
