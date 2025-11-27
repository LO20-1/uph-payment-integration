package valid.uph.webapp.model.dto;

import java.time.LocalDateTime;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class BeasiswaBlockDto {
    private String studentId;
    private LocalDateTime blockStartDate;
    private LocalDateTime blockEndDate;
}
