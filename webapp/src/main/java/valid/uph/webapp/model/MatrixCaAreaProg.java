package valid.uph.webapp.model;


import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;
import valid.uph.webapp.model.key.MatrixCaAreaProgId;
import java.time.LocalDateTime;

@Entity
@Getter
@Setter
@Table(name = "Matrix_CA_Area_Prog")
public class MatrixCaAreaProg {

    @EmbeddedId
    private MatrixCaAreaProgId id;

    @Column(name = "Sofi_Code")
    private String sofiCode;

    @Column(name = "Input_By")
    private String inputBy;

    @Column(name = "Input_Date")
    private LocalDateTime inputDate;

    @Column(name = "Update_By")
    private String updateBy;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;
}
