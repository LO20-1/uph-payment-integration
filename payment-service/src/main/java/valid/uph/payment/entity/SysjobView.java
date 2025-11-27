package valid.uph.payment.entity;

import java.math.BigInteger;
import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

/**
 * entity for sysjobview
 */
@Entity
@Table(name = "msdb.dbo.sysjobs_view")
public class SysjobView {

    @Id
    @Column(name = "job_id", columnDefinition = "uniqueidentifier")
    private String jobId;

    @Column(name = "originating_server")
    private String originatingServer;

    @Column(name = "name")
    private String name;

    @Column(name = "enabled")
    private Boolean enabled;

    @Column(name = "description")
    private String description;

    @Column(name = "start_step_id")
    private Integer startStepId;

    @Column(name = "category_id")
    private Integer categoryId;

    @Column(name = "owner_sid")
    private String ownerSid;

    @Column(name = "notify_level_eventlog")
    private Integer notifyLevelEventlog;

    @Column(name = "notify_level_email")
    private Integer notifyLevelEmail;

    @Column(name = "run_requested_date")
    private LocalDateTime runRequestedDate;

    @Column(name = "start_execution_date")
    private LocalDateTime startExecutionDate;

    @Column(name = "last_executed_step_id")
    private Integer lastExecutedStepId;

    @Column(name = "last_executed_step_date")
    private LocalDateTime lastExecutedStepDate;

    @Column(name = "stop_execution_date")
    private LocalDateTime stopExecutionDate;

    @Column(name = "job_history_id")
    private BigInteger jobHistoryId;

    @Column(name = "next_scheduled_run_date")
    private LocalDateTime nextScheduledRunDate;
}
