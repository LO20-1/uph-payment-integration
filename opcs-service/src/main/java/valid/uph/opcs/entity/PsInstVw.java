package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_ITEM_TYPE_TBL entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_INST_VW", schema = "SYSADM")
public class PsInstVw {

    @Id
    @Column(name = "INSTITUTION", length = 5, nullable = false)
    private String institution;

    @Column(name = "DESCRFORMAL", length = 50, nullable = false)
    private String descrFormal;
}
