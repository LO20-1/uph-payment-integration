package valid.uph.payment.repository;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.MatrixAllowBatch;
import valid.uph.payment.entity.MatrixAllowBatchId;

/**
 * Repository for InquiryTrx entity.
 */
@Repository
public interface MatrixAllowBatchRepository 
    extends BaseRepository<MatrixAllowBatch, MatrixAllowBatchId> {
    
    @Query(value = """
        SELECT top 1 Allow_Payment_Batch
        FROM Matrix_Allow_Batch
        WHERE 
            CA_ID = :caId 
            and Channel_Code = :channelCode 
            and getdate() between Begin_Effective_Date and End_Effective_Date
        """, nativeQuery = true)
    Integer getAllowBatch(@Param("caId") String caId, @Param("channelCode") String channelCode);
}
