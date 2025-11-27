package valid.uph.payment.model.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO class for PsUSfWpExclude entity.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsUsfWpExcludeDto {

    private String emplid;
    private LocalDateTime sccRowAddDttm;

}
