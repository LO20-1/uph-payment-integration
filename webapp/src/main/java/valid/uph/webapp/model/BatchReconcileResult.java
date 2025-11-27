package valid.uph.webapp.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Entity
@Table(name = "Batch_Reconsile_Result")
@Data
public class BatchReconcileResult {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "batch_group_id")
    private Long batchGroupId;

    @Column(name = "start_date")
    private LocalDateTime startDate;

    @Column(name = "end_date")
    private LocalDateTime endDate;

    @Column(name = "bank_provider")
    private String bankProvider;

    @Column(name = "trx_epayment")
    private Integer trxEpayment;

    @Column(name = "trx_match")
    private Integer trxMatch;

    @Column(name = "last_updated")
    private LocalDate lastUpdated;
}

