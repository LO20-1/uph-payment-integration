package valid.uph.payment.repository;

import java.time.LocalDateTime;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import valid.uph.payment.entity.SysjobView;

/**
 * Repository for SysObjectActivity entity.
 */
public interface SysObjectActivityRepository
    extends BaseRepository<SysjobView, String> {

    @Query(value = """
        SELECT ISNULL(MAX(a.start_execution_date), DATEADD(HOUR, -1, GETDATE()))
        FROM msdb.dbo.sysjobactivity a
        INNER JOIN msdb.dbo.sysjobs b ON a.job_id = b.job_id
        WHERE b.name = :job
    """, nativeQuery = true)
    LocalDateTime getLatestJobExecutionDate(@Param("job") String job);
        
    
    @Query(value = """
        SELECT COUNT(*)
        FROM msdb.dbo.sysjobactivity ja
        LEFT JOIN msdb.dbo.sysjobhistory jh ON ja.job_history_id = jh.instance_id
        JOIN msdb.dbo.sysjobs j ON ja.job_id = j.job_id
        JOIN msdb.dbo.sysjobsteps js ON ja.job_id = js.job_id 
            AND COALESCE(ja.last_executed_step_id, 0) + 1 = js.step_id
        WHERE ja.start_execution_date IS NOT NULL
        AND ja.stop_execution_date IS NULL
        AND j.name = 'usp_job_payment_epayment_batch'
        AND EXISTS (
            SELECT 1 FROM msdb.dbo.syssessions xx
            WHERE xx.session_id = ja.session_id
            ORDER BY agent_start_date DESC OFFSET 0 ROWS FETCH NEXT 1 ROWS ONLY
        )
    """, nativeQuery = true)
    Integer checkExistPaymentBatch(@Param("job") String job);

}