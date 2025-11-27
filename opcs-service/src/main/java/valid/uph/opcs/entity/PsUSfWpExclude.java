package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_U_SF_WP_EXCLUDE entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_SF_WP_EXCLUDE", schema = "SYSADM")
public class PsUSfWpExclude {

    @Id
    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplid;

    @Column(name = "SCC_ROW_ADD_DTTM")
    private LocalDateTime sccRowAddDttm;

}
