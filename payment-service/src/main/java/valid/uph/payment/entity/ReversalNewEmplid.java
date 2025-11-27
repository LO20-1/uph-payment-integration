package valid.uph.payment.entity;

import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@Entity
@Table(name = "Reversal_New_Emplid")
@Builder
@Getter
@Setter
public class ReversalNewEmplid {

    @Id
    @Column(name = "Trx_Seq_Number")
    private String trxSeqNumber;

    @Column(name = "NewEmplid")
    private String newEmplid;
}

