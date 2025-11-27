package valid.uph.webapp.model.dto;

import lombok.Data;
import java.time.LocalDateTime;

@Data
public class MatrixCaAreaProgDto {
    private String caId;
    private String areaCode;
    private String acadProg;
    private String sofiCode;
    private LocalDateTime beginEffectiveDate;
    private LocalDateTime endEffectiveDate;
    private String inputBy;
    private LocalDateTime inputDate;
    private String updateBy;
    private LocalDateTime updateDate;
}
