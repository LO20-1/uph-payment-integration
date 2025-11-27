package valid.uph.webapp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import valid.uph.webapp.model.BatchReconcileResult;
import valid.uph.webapp.model.dto.projection.BatchReconcileResultProjection;

@Repository
public interface BatchReconcileResultRepository extends JpaRepository<BatchReconcileResult, Long> {

    @Query(value = "SELECT IDENT_CURRENT('Batch_Reconsile_Result')", nativeQuery = true)
    Integer getCurrentIdentityValue();

    @Query(value = """
        SELECT 
            b.start_date AS startDate,
            b.end_date AS endDate,
            b.bank_provider AS bankProvider,
            MAX(b.trx_epayment) AS trxEpayment,
            MAX(b.trx_match) AS trxMatch,
            MAX(b.last_updated) AS lastUpdated,
            CASE WHEN MAX(x.id) <> 0 THEN 'Incomplete' 
                ELSE 'Complete' 
            END AS status
        FROM 
            Batch_Reconsile_Result b
            LEFT JOIN (
                SELECT 
                    [id] = brr.id
                FROM
                    Batch_Reconsile_Result brr
                    JOIN Recap_Upload_Header ruh ON brr.id = ruh.reconsile_batch_id
                    JOIN Recap_Upload_Detail rud ON ruh.recap_log_id = rud.recap_log_id
                WHERE
                    Processed = 'No'
                UNION
                SELECT 
                    [id] = brr.id
                FROM
                    Batch_Reconsile_Result brr
                    JOIN Recap_Upload_Bank_Header ruh ON brr.id = ruh.reconsile_batch_id
                    JOIN Recap_Upload_Bank_Detail rud ON ruh.recap_log_id = rud.recap_log_id
                WHERE
                    Processed = 'No'
            ) as x ON b.id = x.id
        WHERE
            (:startDate IS NULL OR b.start_date = :startDate) 
            AND (:endDate IS NULL OR b.end_date = :endDate) 
            AND (:bankProvider IS NULL OR b.bank_provider = :bankProvider) 
            AND (:batchStatus IS NULL OR CASE WHEN x.id IS NOT NULL THEN 'Incomplete' ELSE 'Complete' END  = :batchStatus) 
        GROUP BY
            b.start_date, b.end_date, b.bank_provider
    """, nativeQuery = true)
    Page<BatchReconcileResultProjection> findBatchReconcileResult(
        @Param("startDate") LocalDate startDate, 
        @Param("endDate") LocalDate endDate, 
        @Param("batchStatus") String batchStatus, 
        @Param("bankProvider") String bankProvider,
        @Param("pageable") Pageable pageable
    );

    @Query(value = """
        SELECT 
            b.start_date AS startDate,
            b.end_date AS endDate,
            b.bank_provider AS bankProvider,
            MAX(b.trx_epayment) AS trxEpayment,
            MAX(b.trx_match) AS trxMatch,
            MAX(b.last_updated) AS lastUpdated,
            CASE WHEN MAX(x.id) <> 0 THEN 'Incomplete' 
                ELSE 'Complete' 
            END AS status
        FROM 
            Batch_Reconsile_Result b
            LEFT JOIN (
                SELECT 
                    [id] = brr.id
                FROM
                    Batch_Reconsile_Result brr
                    JOIN Recap_Upload_Header ruh ON brr.id = ruh.reconsile_batch_id
                    JOIN Recap_Upload_Detail rud ON ruh.recap_log_id = rud.recap_log_id
                WHERE
                    Processed = 'No'
                UNION
                SELECT 
                    [id] = brr.id
                FROM
                    Batch_Reconsile_Result brr
                    JOIN Recap_Upload_Bank_Header ruh ON brr.id = ruh.reconsile_batch_id
                    JOIN Recap_Upload_Bank_Detail rud ON ruh.recap_log_id = rud.recap_log_id
                WHERE
                    Processed = 'No'
            ) as x ON b.id = x.id
        GROUP BY
            b.start_date, b.end_date, b.bank_provider
    """, nativeQuery = true)
    List<BatchReconcileResultProjection> findBatchReconcileResult();

    @Query(value = """
        SELECT 
            b.start_date AS startDate,
            b.end_date AS endDate,
            b.bank_provider AS bankProvider,
            MAX(b.trx_epayment) AS trxEpayment,
            MAX(b.trx_match) AS trxMatch,
            MAX(b.last_updated) AS lastUpdated,
            CASE WHEN MAX(x.id) <> 0 THEN 'Incomplete' 
                ELSE 'Complete' 
            END AS status
        FROM 
            Batch_Reconsile_Result b
            LEFT JOIN (
                SELECT 
                    [id] = brr.id
                FROM
                    Batch_Reconsile_Result brr
                    JOIN Recap_Upload_Header ruh ON brr.id = ruh.reconsile_batch_id
                    JOIN Recap_Upload_Detail rud ON ruh.recap_log_id = rud.recap_log_id
                WHERE
                    Processed = 'No'
                UNION
                SELECT 
                    [id] = brr.id
                FROM
                    Batch_Reconsile_Result brr
                    JOIN Recap_Upload_Bank_Header ruh ON brr.id = ruh.reconsile_batch_id
                    JOIN Recap_Upload_Bank_Detail rud ON ruh.recap_log_id = rud.recap_log_id
                WHERE
                    Processed = 'No'
            ) as x ON b.id = x.id
        GROUP BY
            b.start_date, b.end_date, b.bank_provider
    """, nativeQuery = true)
    Page<BatchReconcileResultProjection> advanceFilterBatchReconcileResult(
        Specification<BatchReconcileResultProjection> spec,
        Pageable pageable
    );

    @Query(value = """
        SELECT 
            ISNULL((
                    SELECT TOP 1 batch_group_id
                    FROM Batch_Reconsile_Result
                    WHERE start_date = :startDate AND end_date = :endDate AND bank_provider = :bankProvider
                ), 
                ISNULL(MAX(batch_group_id) + 1, 1)
            ) 
        FROM Batch_Reconsile_Result
    """, nativeQuery = true)
    long findBatchGroupId(
        @Param("startDate") String startDate,
        @Param("endDate") String endDate,
        @Param("bankProvider") String bankProvider
    );
}
