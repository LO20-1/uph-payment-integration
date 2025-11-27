package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_WMMASTERS entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_WMMASTERS", schema = "INTERFACE")
public class PsWmMasters {

    @Id
    @Column(name = "ID", nullable = false)
    private Long id;

    @Column(name = "ASSET_ID", nullable = false)
    private Long assetId = 0L;

    @Column(name = "OACCESS", nullable = false)
    private Long oaccess = 0L;

    @Column(name = "SUBJECT", nullable = false, length = 255)
    private String subject;

    @Column(name = "ALIAS", nullable = false, length = 255)
    private String alias;

    @Column(name = "INSTITUTION", nullable = false, length = 5)
    private String institution = " ";

    @Column(name = "ACAD_CAREER", nullable = false, length = 4)
    private String acadCareer = " ";

    @Column(name = "ACAD_PROG", nullable = false, length = 5)
    private String acadProg = " ";

    @Column(name = "MASTER_ID", nullable = false)
    private Long masterId = 0L;

    @Column(name = "CONTENT_ID", nullable = false)
    private Long contentId = 0L;

    @Column(name = "VALUE_1", nullable = false, length = 1000)
    private String value1;

    @Column(name = "VALUE_2", nullable = false, length = 1000)
    private String value2;

    @Column(name = "OOPTION", length = 500)
    private String ooption;

    @Column(name = "COMMENTARY", length = 100)
    private String commentary;

    @Column(name = "LANGUAGE", nullable = false, length = 7)
    private String language;

    @Column(name = "STATE", nullable = false)
    private Long state = 0L;

    @Column(name = "PUBLISH_UP", nullable = false)
    private LocalDate publishUp;

    @Column(name = "PUBLISH_DOWN")
    private LocalDate publishDown;

    @Column(name = "ORDERING", nullable = false)
    private Long ordering = 0L;

    @Column(name = "CATID", nullable = false)
    private Long catid = 0L;

    @Column(name = "FEATURED", nullable = false)
    private Long featured = 0L;

    @Column(name = "CHECKED_OUT", nullable = false)
    private Long checkedOut = 0L;

    @Column(name = "CHECKED_OUT_TIME")
    private LocalDate checkedOutTime;

    @Column(name = "CREATED_BY", nullable = false)
    private Long createdBy;

    @Column(name = "CREATED", nullable = false)
    private LocalDate created;

    @Column(name = "MODIFIED_BY", nullable = false)
    private Long modifiedBy;

    @Column(name = "MODIFIED", nullable = false)
    private LocalDate modified;

    @Column(name = "VERSION", nullable = false)
    private Long version = 1L;

    @Column(name = "PARAMS", nullable = false)
    private String params;

}
