package valid.uph.opcs.model.request;

import jakarta.validation.constraints.NotBlank;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

/**
 * Create request class for PS_WMMASTERS entity.
 */
@Getter
@Setter
public class WmMastersRequest extends BaseRequest {

    @NotBlank
    private Long id;

    @NotBlank
    private Long assetId;

    @NotBlank
    private Long oaccess;

    @NotBlank
    private String subject;

    @NotBlank
    private String alias;

    @NotBlank
    private String institution;

    @NotBlank
    private String acadCareer;

    @NotBlank
    private String acadProg;

    @NotBlank
    private Long masterId;

    @NotBlank
    private Long contentId;

    @NotBlank
    private String value1;

    @NotBlank
    private String value2;

    private String ooption;

    private String commentary;

    @NotBlank
    private String language;

    @NotBlank
    private Long state;

    @NotBlank
    private LocalDate publishUp;

    private LocalDate publishDown;

    @NotBlank
    private Long ordering;

    @NotBlank
    private Long catid;

    @NotBlank
    private Long featured;

    @NotBlank
    private Long checkedOut;

    private LocalDate checkedOutTime;

    @NotBlank
    private Long createdBy;

    @NotBlank
    private LocalDate created;

    @NotBlank
    private Long modifiedBy;

    @NotBlank
    private LocalDate modified;

    @NotBlank
    private Long version;

    @NotBlank
    private String params;
}
