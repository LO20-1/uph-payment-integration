package valid.uph.payment.repository;

import java.math.BigDecimal;
import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;
import valid.uph.payment.entity.ScreenLayoutMasterSummary;

/**
 * Repository for ScreenLayoutSummaryMaster entity.
 */
@Repository
public interface ScreenLayoutMasterSummaryRepository
    extends BaseRepository<ScreenLayoutMasterSummary, Short> {

    @Query("""
        SELECT s FROM ScreenLayoutMasterSummary s WHERE s.rowNo = :id
        """)
    List<ScreenLayoutMasterSummary> findByIdentity(Short id);

    @Query(value = """
            IF OBJECT_ID('tempdb..#temp2') IS NOT NULL DROP TABLE #temp2;
            CREATE TABLE #temp2 (kd_piut VARCHAR(2), saldo_piutang MONEY);
            INSERT INTO #temp2 (kd_piut, saldo_piutang)
            VALUES ('CF', :trxAmount);

            SELECT a.row_no as rowNo, a.desc_row as descRow,
                   SUM(CASE WHEN b.saldo_piutang > 0 THEN b.saldo_piutang ELSE 0 END) AS trx
            FROM master.Screen_Layout_Master a
            LEFT JOIN #temp2 b ON ASCII(a.kd_piut) = ASCII(b.kd_piut)
            WHERE a.screen_layout_id = :screenLayoutId
            AND a.kd_piut = 'CF'
            GROUP BY a.row_no, a.desc_row
            ORDER BY a.row_no;

            DROP TABLE #temp2;
        """, nativeQuery = true)
    List<ScreenLayoutMasterSummary> findByKdPiut(@Param("trxAmount") BigDecimal trxAmount,
                                                 @Param("screenLayoutId") Short screenLayoutId);

    @Modifying
    @Transactional
    @Query(value = """
        IF OBJECT_ID('tempdb..#temp2') IS NOT NULL DROP TABLE #temp2;
        CREATE TABLE #temp2 (kd_piut VARCHAR(2), saldo_piutang MONEY);
        """, nativeQuery = true)
    void createTemporaryTable();

    @Modifying
    @Transactional
    @Query(value = """
        INSERT INTO #temp2 (kd_piut, saldo_piutang)
        VALUES (:kdPiut, :saldoPiutang);
        """, nativeQuery = true)
    void insertTemporaryTable(@Param("kdPiut") String kdPiut,
                              @Param("saldoPiutang") BigDecimal saldoPiutang);

    @Query(value = """
        SELECT a.row_no, a.desc_row, trx = ISNULL(SUM(b.saldo_piutang), 0)
        FROM Screen_Layout_Master a
        LEFT JOIN Credit_Balance b ON a.kd_piut = b.kd_piut AND b.saldo_piutang > 0
        WHERE a.screen_layout_id = :screenLayoutId
        GROUP BY a.row_no, a.desc_row
        ORDER BY a.row_no;
        """, nativeQuery = true)
    List<ScreenLayoutMasterSummary> findInquiryFinalResult(
        @Param("screenLayoutId") Short screenLayoutId);

    @Query(value = """
        SELECT a.row_no, a.desc_row, trx = ISNULL(SUM(b.saldo_piutang), 0)
        FROM Screen_Layout_Master a
        LEFT JOIN Credit_Balance b ON a.kd_piut = b.kd_piut AND b.saldo_piutang > 0
        AND b.inquiry_id = :inquiryId
        WHERE a.screen_layout_id = :screenLayoutId
        GROUP BY a.row_no, a.desc_row
        ORDER BY a.row_no;
        """, nativeQuery = true)
    List<ScreenLayoutMasterSummary> findInquiryFinalResult2(
        @Param("screenLayoutId") Short screenLayoutId, @Param("inquiryId") String inquiryId);

    @Query(value = """
        SELECT a.row_no, a.desc_row, trx = ISNULL(SUM(b.saldo_piutang), 0)
        FROM master.Struk_Layout_Master a
        LEFT JOIN #temp2 b ON a.kd_piut = b.kd_piut AND b.saldo_piutang > 0
        WHERE a.Struk_layout_id = :strukLayoutId
        GROUP BY a.row_no, a.desc_row
        ORDER BY a.row_no;
        """, nativeQuery = true)
    List<ScreenLayoutMasterSummary> findPaymentFinalResult(
        @Param("strukLayoutId") Short strukLayoutId);
}
