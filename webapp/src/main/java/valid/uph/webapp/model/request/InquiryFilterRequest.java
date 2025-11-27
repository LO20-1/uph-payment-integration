package valid.uph.webapp.model.request;
import java.time.LocalDate;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
public class InquiryFilterRequest {
    private String studentId;
    private LocalDate paymentDateFrom;
    private LocalDate paymentDateTo;
}

