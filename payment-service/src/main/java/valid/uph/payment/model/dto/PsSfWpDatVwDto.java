package valid.uph.payment.model.dto;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO for PsSfWpDatVw entity to be used in API responses.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfWpDatVwDto {

    private String institution;
    private String acadCareer;
    private String emplid;
    private String name;
    private String campusId;
    private String acadProg;
    private String descr;
}
