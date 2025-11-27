package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

/**
 * Create Request class for PS_WMFORMSEQUENCE entity.
 */
@Getter
@Setter
public class WmFormSequenceRequest extends BaseRequest {

    @NotBlank
    private String institution;

    @NotBlank
    private Long mediaType;

    @NotBlank
    private String acadCareer;

    @NotBlank
    private String prefixForm;

    @NotBlank
    private Long resetCtrFlag;

    private Long lastCtrNumber;

    private LocalDate lastCtrRstDt;

    @NotBlank
    private LocalDate beginEffDt;

    @NotBlank
    private LocalDate endEffDt;

    @NotBlank
    private String createdBy;

    @NotBlank
    private LocalDate created;

    @NotBlank
    private String modifiedBy;

    @NotBlank
    private LocalDate modified;

    @NotBlank
    private Long id;

    @NotBlank
    private Long checkedOut;

    private LocalDate checkedOutTime;

    private String params;

    private String name;

    private LocalDate lastCtrModified;

    private String thnAkademik;
}
