package valid.uph.webapp.model.key;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import lombok.*;

import java.io.Serializable;
import java.time.LocalDateTime;

@Embeddable
@Data
@NoArgsConstructor
@AllArgsConstructor
public class MatrixCaAreaProgId implements Serializable {

    @Column(name = "CA_ID")
    private String caId;

    @Column(name = "Area_Code")
    private String areaCode;

    @Column(name = "Acad_Prog")
    private String acadProg;

    @Column(name = "Begin_Effective_Date")
    private LocalDateTime beginEffectiveDate;

    @Column(name = "End_Effective_Date")
    private LocalDateTime endEffectiveDate;
}
