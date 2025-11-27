package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import valid.uph.opcs.entity.id.PsSfCaIdId;

/**
 * PS_U_SF_CA_ID entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_SF_CA_ID", schema = "SYSADM")
@IdClass(PsSfCaIdId.class)
public class PsSfCaId {

    @Id
    @Column(name = "INSTITUTION", nullable = false, length = 5)
    private String institution;

    @Id
    @Column(name = "CA_ID", nullable = false, length = 10)
    private String caId;

    @Column(name = "BANK_NM", nullable = false, length = 40)
    private String bankName;

    @Column(name = "DESCR100", nullable = false, length = 100)
    private String description;

    @Column(name = "CHANNEL_ID", nullable = false, length = 4)
    private String channelId;
}
