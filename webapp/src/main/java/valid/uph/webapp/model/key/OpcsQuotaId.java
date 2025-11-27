package valid.uph.webapp.model.key;

import java.io.Serializable;

import jakarta.persistence.Column;
import jakarta.persistence.Embeddable;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Embeddable
public class OpcsQuotaId implements Serializable {
    @Column(name = "AREA_CODE")
    private String areaCode;

    @Column(name = "ACAD_PROG")
    private String acadProg;

    @Column(name = "STRM")
    private String strm;
}