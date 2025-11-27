package valid.uph.payment.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import valid.uph.payment.entity.SysjobView;

/**
 * Repository for SysjobView entity.
 */
public interface SysjobViewRepository
    extends BaseRepository<SysjobView, String> {

    @Query(value = """
        SELECT TOP 1 1 
        FROM msdb.dbo.sysjobs_view job 
        INNER JOIN msdb.dbo.sysjobactivity activity ON job.job_id = activity.job_id 
        WHERE activity.run_Requested_date IS NOT NULL  
        AND activity.stop_execution_date IS NULL  
        AND job.name = :jobName
        """, nativeQuery = true) 
    Integer checkExistPaymentBatch(@Param("jobName") String jobName);
    
}