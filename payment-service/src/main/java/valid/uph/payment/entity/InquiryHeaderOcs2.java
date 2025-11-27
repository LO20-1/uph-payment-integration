package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * Inquiry Header OCS2 entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "Inquiry_Header_OCS2")
public class InquiryHeaderOcs2 {

    @Id
    @Column(name = "inquiry_id", nullable = false, length = 30)
    private String inquiryId;

    @Column(name = "INSTITUTION", length = 5)
    private String institution;

    @Column(name = "ACAD_CAREER", length = 4)
    private String acadCareer;

    @Column(name = "ACAD_PROG", length = 10)
    private String acadProg;

    @Column(name = "STDNT_CAR_NBR")
    private Long stdntCarNbr;

    @Column(name = "EFFDT")
    private LocalDateTime effdt;

    @Column(name = "EFFSEQ")
    private Long effseq;

    @Column(name = "PROG_STATUS", length = 5)
    private String progStatus;

    @Column(name = "PROG_ACTION", length = 4)
    private String progAction;

    @Column(name = "ACTION_DT")
    private LocalDateTime actionDt;

    @Column(name = "[METHOD]", length = 15)
    private String method;
}
