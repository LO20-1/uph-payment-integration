package valid.uph.opcs.entity;


import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Lob;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;
import valid.uph.opcs.entity.id.PsMsgCatDefineId;

/**
 * PSMSGCATDEFN entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PSMSGCATDEFN", schema = "SYSADM")
@IdClass(PsMsgCatDefineId.class)
public class PsMsgCatDefine {

    @Id
    @Column(name = "MESSAGE_SET_NBR", nullable = false)
    private Long messageSetNbr;

    @Id
    @Column(name = "MESSAGE_NBR", nullable = false)
    private Long messageNbr;

    @Column(name = "MESSAGE_TEXT", length = 100, nullable = false)
    private String messageText;

    @Column(name = "MSG_SEVERITY", length = 1, nullable = false)
    private String msgSeverity;

    @Column(name = "LAST_UPDATE_DTTM", nullable = false)
    private LocalDateTime lastUpdateDttm;

    @Lob
    @Column(name = "DESCRLONG")
    private String descrLong;
}
