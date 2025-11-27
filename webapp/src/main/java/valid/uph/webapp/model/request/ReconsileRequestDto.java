package valid.uph.webapp.model.request;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.webapp.model.dto.ReconsileResultDto;

@Setter 
@Getter
@AllArgsConstructor
@NoArgsConstructor
public class ReconsileRequestDto {
    private List<ReconsileResultDto> markedRecap;
    private String startDate;
    private String endDate;
}
