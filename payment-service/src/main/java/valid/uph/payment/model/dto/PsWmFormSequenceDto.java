package valid.uph.payment.model.dto;

import java.time.LocalDate;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

/**
 * DTO class for PS_WMFORMSEQUENCE entity.
 */
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsWmFormSequenceDto {

    private String institution;
    private Long mediaType;
    private String acadCareer;
    private String prefixForm;
    private Long resetCtrFlag;
    private Long lastCtrNumber;
    private LocalDate lastCtrRstDt;
    private LocalDate beginEffDt;
    private LocalDate endEffDt;
    private String createdBy;
    private LocalDate created;
    private String modifiedBy;
    private LocalDate modified;
    private Long id;
    private Long checkedOut;
    private LocalDate checkedOutTime;
    private String params;
    private String name;
    private LocalDate lastCtrModified;
    private String thnAkademik;

}
