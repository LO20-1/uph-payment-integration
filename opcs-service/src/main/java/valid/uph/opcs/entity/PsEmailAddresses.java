package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PS_EMAIL_ADDRESSES", schema = "SYSADM")
@IdClass(PsEmailAddresses.class)
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsEmailAddresses {

    @Id
    @Column(name = "EMPLID", nullable = false, length = 11)
    private String emplid;

    @Id
    @Column(name = "E_ADDR_TYPE", nullable = false, length = 4)
    private String eAddrType;

    @Column(name = "EMAIL_ADDR", nullable = false, length = 70)
    private String emailAddr;

    @Column(name = "PREF_EMAIL_FLAG", nullable = false, length = 1)
    private String prefEmailFlag;
}
