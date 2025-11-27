package valid.uph.payment.model.dto.usppaymentepaymentocsmodifrequest;

import lombok.*;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ReversalResponse {
    private String responCode;            
    private String responDescription;     
    private String studentId;             
    private BigDecimal trxAmount;          
    private BigDecimal admin;              
    private String mlpoRef;          
    private LocalDate tglReversal;           
    private LocalTime jamReversal;           
    private String caId;                  
    private String channelCode;           
}

