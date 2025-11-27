package valid.uph.payment.model.dto.key;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class StudentCaScreenStrukLayoutKey{
    @Column(name = "CA_ID", nullable = false, length = 10)
    private String caId;

    @Column(name = "Area_Code", nullable = false, length = 3)
    private String areaCode;

    @Column(name = "Student_type_id", nullable = false, length = 2)
    private String studentTypeId;
}
