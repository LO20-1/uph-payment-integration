package valid.uph.webapp.model.dto;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class OpcsQuotaDto {
    private String areaCode;
    private String acadProg;
    private String strm;
    private Integer kuotaAwal;
    private LocalDateTime kuotaAsOff;
    private Integer kuotaCur;
}
