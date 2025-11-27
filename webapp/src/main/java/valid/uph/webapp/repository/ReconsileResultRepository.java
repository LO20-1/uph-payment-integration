package valid.uph.webapp.repository;

import java.time.LocalDate;
import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import jakarta.transaction.Transactional;
import valid.uph.webapp.model.ReconsileResult;
import valid.uph.webapp.model.dto.projection.ReconcileFileDetail;
import valid.uph.webapp.model.dto.projection.ReconsileProjection;
import valid.uph.webapp.model.dto.projection.ReconsileResultProjection;
import valid.uph.webapp.model.request.ReconsileResultsRequest;

@Repository
public interface ReconsileResultRepository extends JpaRepository<ReconsileResult, Integer>, JpaSpecificationExecutor<ReconsileResult> {

    @Query(value = """
        SELECT 
            p.Student_Id,
            p.Trx_Seq_Number,
            p.Trx_Amount,
            p.Payment_Date,
            r.status
        FROM
            Payment_Trx p
            left join reconsile_result r 
            ON p.student_id = r.student_id
            AND p.trx_amount = r.epayment_amount
            AND ABS(DATEDIFF(DAY, p.payment_date, r.transaction_date)) <= 7
        WHERE 
            CAST(p.payment_date AS DATE) between :start and :end
        """, nativeQuery = true)
    List<ReconsileProjection> findValidatedPaymentByDateRange(@Param("start") LocalDate start, @Param("end") LocalDate end);

    @Query(value = """
        EXECUTE show_syb_reconciled_data :start, :end
        """, nativeQuery = true)
    List<ReconsileResultProjection> findAndReconsileSybData(@Param("start") String start, @Param("end") String end);

    @Query(value = """
        EXECUTE show_bank_reconciled_data :start, :end
        """, nativeQuery = true)
    List<ReconsileResultProjection> findAndReconsileBankData(@Param("start") String start, @Param("end") String end);


    @Modifying
    @Transactional
    @Query(value = """
        MERGE Reconsile_Result AS target
        USING (
            VALUES (
                CAST(:#{#recon.studentId} AS VARCHAR(15)), 
                CAST(:#{#recon.transactionRef} AS VARCHAR(50)),
                CAST(:#{#recon.transactionDate} AS DATE), 
                CAST(:#{#recon.transactionTime} AS TIME),
                CAST(:#{#recon.epaymentAmount} AS MONEY),
                CAST(:#{#recon.bankAmount} AS MONEY),
                CAST(:#{#recon.sybAmount} AS MONEY),
                CAST(:#{#recon.validationDate} AS DATE),
                CAST(:#{#recon.reversal} AS VARCHAR(10)),
                CAST(:#{#recon.status} AS VARCHAR(25)),
                CAST(:batchId AS INT)
            )
        ) AS source(
            student_id, transaction_ref, transaction_date, transaction_time,
            epayment_amount, bank_amount, syb_amount, validation_date,
            reversal, status, batch_id
        )
        ON 
            ISNULL(target.student_id, '') = ISNULL(source.student_id, '')
            AND (
                target.transaction_date IS NOT NULL AND source.transaction_date IS NOT NULL
                AND ABS(DATEDIFF(DAY, target.transaction_date, source.transaction_date)) <= 7
            )
            AND 
            COALESCE(
                CAST(target.epayment_amount AS DECIMAL(18,2)), 
                CAST(target.bank_amount AS DECIMAL(18,2)), 
                CAST(target.syb_amount AS DECIMAL(18,2)), 
                CAST(0 AS DECIMAL(18,2))
            ) = 
            COALESCE(
                CAST(source.epayment_amount AS DECIMAL(18,2)), 
                CAST(source.bank_amount AS DECIMAL(18,2)), 
                CAST(source.syb_amount AS DECIMAL(18,2)), 
                CAST(0 AS DECIMAL(18,2))
            )
        WHEN MATCHED THEN
            UPDATE SET 
                target.transaction_ref = COALESCE(source.transaction_ref,target.transaction_ref),
                target.transaction_time = source.transaction_time,
                target.bank_amount = COALESCE(source.bank_amount, target.bank_amount),
                target.syb_amount = COALESCE(source.syb_amount,target.syb_amount),
                target.validation_date = COALESCE(source.validation_date,target.validation_date),
                target.reversal = COALESCE(source.reversal,target.reversal),
                target.status = source.status,
                target.batch_id = source.batch_id
        WHEN NOT MATCHED THEN
            INSERT (
                student_id, transaction_ref, transaction_date, transaction_time,
                epayment_amount, bank_amount, syb_amount, validation_date,
                reversal, status, batch_id
            )
            VALUES (
                source.student_id, source.transaction_ref, source.transaction_date, source.transaction_time,
                source.epayment_amount, source.bank_amount, source.syb_amount, source.validation_date,
                source.reversal, source.status, source.batch_id
            );
        """, nativeQuery = true)
    void upsertReconsileRecord(@Param("recon") ReconsileResultProjection recon, @Param("batchId") int batchId);

    
    @Modifying
    @Transactional
    @Query(value = """
        UPDATE Recap_Upload_Detail
        SET Processed = 'Yes'
        WHERE CAST(Trx_Date AS DATE) between :start and :end
        AND Processed = 'No';

        UPDATE Recap_Upload_Bank_Detail
        SET Processed = 'Yes'
        WHERE CAST(Trx_Date AS DATE) between :start and :end
        AND Processed = 'No';
        """, nativeQuery = true)
    void updateProccedData(@Param("start") String start, @Param("end") String end);

    @Query(value = """
        SELECT 
            unioned.recap_date AS recapDate,
            unioned.File_Name AS fileName,
            unioned.Start_Date AS startDate,
            unioned.End_Date AS endDate,
            unioned.Transaction_Found AS transactionFound,
            unioned.Transaction_Count AS transactionCount
        FROM (
            SELECT 
                h.reconsile_batch_id,
                h.recap_date,
                h.recap_filename AS File_Name,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date,
                (
                    SELECT COUNT(*) 
                    FROM payment_trx pt 
                    WHERE CAST(pt.payment_date AS DATE) BETWEEN h.Start_Process_Date AND h.End_Process_Date
                ) AS Transaction_Found,
                h.summary_trx_number AS Transaction_Count
            FROM Recap_Upload_Bank_Header h
            UNION ALL
            SELECT 
                h.reconsile_batch_id,
                h.recap_date,
                h.recap_filename AS File_Name,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date,
                (
                    SELECT COUNT(*) 
                    FROM payment_trx pt 
                    WHERE CAST(pt.payment_date AS DATE) BETWEEN h.Start_Process_Date AND h.End_Process_Date
                ) AS Transaction_Found,
                h.summary_trx_number AS Transaction_Count
            FROM Recap_Upload_Header h
        ) AS unioned
        JOIN Batch_Reconsile_Result b ON unioned.reconsile_batch_id = b.id
        WHERE
            (:startDate IS NULL OR unioned.Start_Date >= :startDate)
            AND (:endDate IS NULL OR unioned.End_Date <= :endDate)
            AND (:bankProvider IS NULL OR b.bank_provider = :bankProvider)
        ORDER BY unioned.Start_Date DESC
        """,
        countQuery = """
        SELECT COUNT(*) 
        FROM (
            SELECT 
                h.reconsile_batch_id,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date
            FROM Recap_Upload_Bank_Header h
            UNION ALL
            SELECT 
                h.reconsile_batch_id,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date
            FROM Recap_Upload_Header h
        ) AS unioned
        JOIN Batch_Reconsile_Result b ON unioned.reconsile_batch_id = b.id
        WHERE
            (:startDate IS NULL OR unioned.Start_Date >= :startDate)
            AND (:endDate IS NULL OR unioned.End_Date <= :endDate)
            AND (:bankProvider IS NULL OR b.bank_provider = :bankProvider)
        """,
        nativeQuery = true)
    Page<ReconcileFileDetail> findReconocileFileDetail(
        @Param("startDate") LocalDate startDate,
        @Param("endDate") LocalDate endDate,
        @Param("bankProvider") String bankProvider, 
        Pageable pageable
    );
    
        @Query(value = """
        SELECT 
            unioned.recap_date AS recapDate,
            unioned.File_Name AS fileName,
            unioned.Start_Date AS startDate,
            unioned.End_Date AS endDate,
            unioned.Transaction_Found AS transactionFound,
            unioned.Transaction_Count AS transactionCount
        FROM (
            SELECT 
                h.reconsile_batch_id,
                h.recap_date,
                h.recap_filename AS File_Name,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date,
                (
                    SELECT COUNT(*) 
                    FROM payment_trx pt 
                    WHERE CAST(pt.payment_date AS DATE) BETWEEN h.Start_Process_Date AND h.End_Process_Date
                ) AS Transaction_Found,
                h.summary_trx_number AS Transaction_Count
            FROM Recap_Upload_Bank_Header h
            UNION ALL
            SELECT 
                h.reconsile_batch_id,
                h.recap_date,
                h.recap_filename AS File_Name,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date,
                (
                    SELECT COUNT(*) 
                    FROM payment_trx pt 
                    WHERE CAST(pt.payment_date AS DATE) BETWEEN h.Start_Process_Date AND h.End_Process_Date
                ) AS Transaction_Found,
                h.summary_trx_number AS Transaction_Count
            FROM Recap_Upload_Header h
        ) AS unioned
        JOIN Batch_Reconsile_Result b ON unioned.reconsile_batch_id = b.id
        ORDER BY unioned.Start_Date DESC
        """,
        countQuery = """
        SELECT COUNT(*) 
        FROM (
            SELECT 
                h.reconsile_batch_id,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date
            FROM Recap_Upload_Bank_Header h
            UNION ALL
            SELECT 
                h.reconsile_batch_id,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date
            FROM Recap_Upload_Header h
        ) AS unioned
        JOIN Batch_Reconsile_Result b ON unioned.reconsile_batch_id = b.id
        """,
        nativeQuery = true)
    List<ReconcileFileDetail> findReconocileFileDetail();

    @Query(value = """
        SELECT a.*
        FROM 
            reconsile_result a
        join 
            Batch_Reconsile_Result b on b.id = a.batch_id
        WHERE
            (:#{#request.status} IS NULL OR status = :#{#request.status})
            AND (:#{#request.trxDate} IS NULL OR transaction_date = :#{#request.trxDate})
            AND (:#{#request.validationDate} IS NULL OR validation_date = :#{#request.validationDate})
            AND (:#{#request.bankProvider} IS NULL OR bank_provider = :#{#request.bankProvider})
            AND (:#{#request.startDate} IS NULL OR b.start_date >= :#{#request.startDate}) 
            AND (:#{#request.endDate} IS NULL OR b.end_date <= :#{#request.endDate}) 
        """, nativeQuery = true)
    List<ReconsileResult> getFilteredReconsiliationResults(@Param("request") ReconsileResultsRequest requets);



    @Query(value = """
        SELECT 
            unioned.recap_date AS recapDate,
            unioned.File_Name AS fileName,
            unioned.Start_Date AS startDate,
            unioned.End_Date AS endDate,
            unioned.Transaction_Found AS transactionFound,
            unioned.Transaction_Count AS transactionCount
        FROM (
            SELECT 
                h.reconsile_batch_id,
                h.recap_date,
                h.recap_filename AS File_Name,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date,
                (
                    SELECT COUNT(*) 
                    FROM payment_trx pt 
                    WHERE CAST(pt.payment_date AS DATE) BETWEEN h.Start_Process_Date AND h.End_Process_Date
                ) AS Transaction_Found,
                h.summary_trx_number AS Transaction_Count
            FROM Recap_Upload_Bank_Header h
            UNION ALL
            SELECT 
                h.reconsile_batch_id,
                h.recap_date,
                h.recap_filename AS File_Name,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date,
                (
                    SELECT COUNT(*) 
                    FROM payment_trx pt 
                    WHERE CAST(pt.payment_date AS DATE) BETWEEN h.Start_Process_Date AND h.End_Process_Date
                ) AS Transaction_Found,
                h.summary_trx_number AS Transaction_Count
            FROM Recap_Upload_Header h
        ) AS unioned
        JOIN Batch_Reconsile_Result b ON unioned.reconsile_batch_id = b.id
        ORDER BY unioned.Start_Date DESC
        """,
        countQuery = """
        SELECT COUNT(*) 
        FROM (
            SELECT 
                h.reconsile_batch_id,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date
            FROM Recap_Upload_Bank_Header h
            UNION ALL
            SELECT 
                h.reconsile_batch_id,
                h.Start_Process_Date AS Start_Date,
                h.End_Process_Date AS End_Date
            FROM Recap_Upload_Header h
        ) AS unioned
        JOIN Batch_Reconsile_Result b ON unioned.reconsile_batch_id = b.id
        """,
        nativeQuery = true)
    Page<ReconcileFileDetail> findAdvanceFilterFileReconcileDetailResult(
        Specification<ReconcileFileDetail> spec,
        Pageable pageable
    );
}
