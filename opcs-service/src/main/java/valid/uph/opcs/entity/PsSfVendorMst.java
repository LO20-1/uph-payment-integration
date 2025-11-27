package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import valid.uph.opcs.entity.id.PsSfVendorMstId;

/**
 * PS_U_SF_VENDOR_MST entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_SF_VENDOR_MST", schema = "SYSADM")
@IdClass(PsSfVendorMstId.class)
public class PsSfVendorMst {

    @Id
    @Column(name = "INSTITUTION", nullable = false, length = 5)
    private String institution;

    @Id
    @Column(name = "CA_ID", nullable = false, length = 10)
    private String caId;

    @Column(name = "NAME1", nullable = false, length = 40)
    private String name;

    @Column(name = "U_SHARED_KEY", nullable = false, length = 100)
    private String sharedKey;

    @Column(name = "U_SCRIPT_NAME", nullable = false, length = 100)
    private String scriptName;

    @Column(name = "ACTIVE_FLAG", nullable = false, length = 1)
    private String activeFlag;
}
