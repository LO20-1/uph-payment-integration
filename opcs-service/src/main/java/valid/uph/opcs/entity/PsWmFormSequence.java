package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_WMFORMSEQUENCE entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_WMFORMSEQUENCE", schema = "INTERFACE")
public class PsWmFormSequence {

    @Column(name = "INSTITUTION", nullable = false, length = 10)
    private String institution;

    @Column(name = "MEDIA_TYPE", nullable = false)
    private Long mediaType;

    @Column(name = "ACAD_CAREER", nullable = false, length = 5)
    private String acadCareer;

    @Column(name = "PREFIX_FORM", nullable = false, length = 10)
    private String prefixForm;

    @Column(name = "RESET_CTR_FLAG", nullable = false)
    private Long resetCtrFlag;

    @Column(name = "LAST_CTR_NUMBER")
    private Long lastCtrNumber;

    @Column(name = "LAST_CTR_RST_DT")
    private LocalDateTime lastCtrRstDt;

    @Column(name = "BEGIN_EFF_DT", nullable = false)
    private LocalDateTime beginEffDt;

    @Column(name = "END_EFF_DT", nullable = false)
    private LocalDateTime endEffDt;

    @Column(name = "CREATED_BY", nullable = false, length = 30)
    private String createdBy;

    @Column(name = "CREATED", nullable = false)
    private LocalDateTime created;

    @Column(name = "MODIFIED_BY", nullable = false, length = 30)
    private String modifiedBy;

    @Column(name = "MODIFIED", nullable = false)
    private LocalDateTime modified;

    @Id
    @Column(name = "ID", nullable = false)
    private Long id;

    @Column(name = "CHECKED_OUT", nullable = false)
    private Long checkedOut;

    @Column(name = "CHECKED_OUT_TIME")
    private LocalDateTime checkedOutTime;

    @Column(name = "PARAMS")
    private String params;

    @Column(name = "NAME", length = 50)
    private String name;

    @Column(name = "LAST_CTR_MODIFIED")
    private LocalDateTime lastCtrModified;

    @Column(name = "THN_AKADEMIK", length = 4)
    private String thnAkademik;

}
