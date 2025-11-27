package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PS_U_SF_WP_DAT_VW", schema = "SYSADM")
@Getter
@Setter
@NoArgsConstructor
public class PsSfWpDatVw {

    @Id
    @Column(name = "EMPLID")
    private String emplid;

    @Column(name = "INSTITUTION")
    private String institution;

    @Column(name = "ACAD_CAREER")
    private String acadCareer;

    @Column(name = "NAME")
    private String name;

    @Column(name = "CAMPUS_ID")
    private String campusId;

    @Column(name = "ACAD_PROG")
    private String acadProg;

    @Column(name = "DESCR")
    private String descr;
}
