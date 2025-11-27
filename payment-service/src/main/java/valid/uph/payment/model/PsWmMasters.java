package valid.uph.payment.model;

import jakarta.persistence.Column;
import jakarta.persistence.Id;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_WMMASTERS entity class.
 */
@Getter
@Setter
public class PsWmMasters {
    private Long id;
    private Long assetId;
    private Long oaccess;
    private String subject;
    private String alias;
    private String institution;
    private String acadCareer;
    private String acadProg;
    private Long masterId;
    private Long contentId;
    private String value1;
    private String value2;
    private String ooption;
    private String commentary;
    private String language;
    private Long state;
    private LocalDate publishUp;
    private LocalDate publishDown;
    private Long ordering;
    private Long catid;
    private Long featured;
    private Long checkedOut;
    private LocalDate checkedOutTime;
    private Long createdBy;
    private LocalDate created;
    private Long modifiedBy;
    private LocalDate modified;
    private Long version;
    private String params;

}
