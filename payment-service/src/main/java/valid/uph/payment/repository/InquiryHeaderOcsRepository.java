package valid.uph.payment.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.InquiryHeaderOcs;
import valid.uph.payment.model.dto.InquiryOcsUspPepOcsModif;

/**
 * Repository for InquiryHeaderOcs entity.
 */
@Repository
public interface InquiryHeaderOcsRepository extends BaseRepository<InquiryHeaderOcs, String> {

    @Query("""
        SELECT i FROM InquiryHeaderOcs i WHERE i.inquiryId = :id
        """)
    List<InquiryHeaderOcs> findByIdentity(Long id);

    @Query("SELECT COALESCE(MAX(i.id), 0) FROM InquiryHeaderOcs i")
    Long getLatestInquiryId();

    @Query(value = "SELECT * FROM Inquiry_Header_OCS iho " +
        "WHERE iho.Student_Id = :studentId " +
        "AND CONVERT(VARCHAR(23), iho.Inquiry_Date, 121) BETWEEN :formattedStartDate AND :formattedEndDate", nativeQuery = true)
    InquiryHeaderOcs findOngoing(@Param("studentId") String studentId,
                                 @Param("formattedStartDate") String formattedStartDate,
                                 @Param("formattedEndDate") String formattedEndDate);

    @Query("""
        SELECT iho
        FROM InquiryHeaderOcs iho
        WHERE iho.studentId = :studentId
        ORDER BY iho.inquiryId DESC
        """)
    List<InquiryHeaderOcs> findByStudentId(@Param("studentId") String studentId);

    @Query(value = """
            SELECT *
            FROM Inquiry_Header_OCS iho
            WHERE iho.Student_Id = :studentId
            AND iho.Inquiry_Date >= :batasInquiry
            AND NOT EXISTS (
                SELECT 1
                FROM Payment_Trx pt
                WHERE pt.Student_Id = :studentId
                AND pt.Inquiry_ID = iho.Inquiry_ID
                AND pt.Respon_Code = '00'
            )
            ORDER BY iho.Inquiry_ID DESC
        """, nativeQuery = true)
    List<InquiryHeaderOcs> findPayment(
        @Param("studentId") String studentId,
        @Param("batasInquiry") LocalDateTime batasInquiry
    );

    @Query(value = """
            select top 1 
                a.inquiry_id,
                a.Trx_Amount,
                a.EmplID,
                a.campus_id,
                a.nama,
                a.JENJANG,
                case when a.Thn_Masuk is null or a.Thn_Masuk = '' then a.THN_AKD else a.Thn_Masuk end as Thn_Masuk,
                case when a.Piutang_Sem = ' ' then null else a.Piutang_Sem end as Piutang_Sem,
                case when a.Piutang_Thn = ' ' then null else a.Piutang_Sem end as Piutang_Thn,
                case when a.THN_AKD is null or a.THN_AKD = '' then a.Thn_Masuk else a.THN_AKD end as Thn_Akd,
                a.SEM_AKD,
                a.FLAG_UPDATE_KUOTA,
                a.ACAD_PROG,
                a.STRM,
                X.INSTITUTION 
            from 
                Inquiry_Header_OCS a
                LEFT JOIN Inquiry_Header_OCS2 X on X.inquiry_id = a.inquiry_id
            where 
                a.Student_id = :studentId 
                and a.inquiry_date >= :batasInquiry
                and not exists (
                    select 1 
                    from Payment_Trx b 
                    where 
                        b.Student_id = :studentId 
                        and b.inquiry_id = a.inquiry_id 
                        and b.Respon_Code = '00'
                )
                and a.Respon_Code = '00'
            order by a.inquiry_id desc
        """, nativeQuery = true)
    InquiryOcsUspPepOcsModif findInquiryTransaction(
        @Param("studentId") String studentId,
        @Param("batasInquiry") LocalDateTime batasInquiry
    );

    @Query(value = """
            SELECT top 1 * 
            FROM Inquiry_Header_OCS 
            WHERE 
                Student_id = :studentId
                AND inquiry_id = :inquiryId
        """, nativeQuery = true)
    InquiryHeaderOcs findInquiryFlagWithId(
        @Param("studentId") String studentId,
        @Param("inquiryId") String inquiryId
    );
}
