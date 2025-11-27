package valid.uph.webapp.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.EmbeddedId;
import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.Setter;
import valid.uph.webapp.model.key.OpcsQuotaId;

@Entity
@Table(name = "opcs_kuota")
@Getter
@Setter
public class OpcsQuota {

    @EmbeddedId
    private OpcsQuotaId id;

    @Column(name = "KUOTA_AWAL")
    private Integer kuotaAwal;

    @Column(name = "KUOTA_AS_OFF")
    private LocalDateTime kuotaAsOff;

    @Column(name = "KUOTA_CUR")
    private Integer kuotaCur;
}

