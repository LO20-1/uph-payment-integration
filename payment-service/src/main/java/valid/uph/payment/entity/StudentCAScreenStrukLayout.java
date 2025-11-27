package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import valid.uph.payment.model.dto.key.StudentCaScreenStrukLayoutKey;

/**
 * Student CA Screen Struk Layout entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Student_CA_Screen_Struk_Layout")
public class StudentCAScreenStrukLayout {

    @EmbeddedId
    private StudentCaScreenStrukLayoutKey id;

    @Column(name = "Screen_Layout_ID")
    private Short screenLayoutId;

    @Column(name = "Struk_Layout_ID")
    private Short strukLayoutId;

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
