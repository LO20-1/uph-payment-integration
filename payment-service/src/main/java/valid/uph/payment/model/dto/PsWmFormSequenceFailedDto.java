package valid.uph.payment.model.dto;

import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsWmFormSequenceFailed entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsWmFormSequenceFailedDto {

    private Long id;

    private Long lastVal;

    private LocalDateTime created;
}
