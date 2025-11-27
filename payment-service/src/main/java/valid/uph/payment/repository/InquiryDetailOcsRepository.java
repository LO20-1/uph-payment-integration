package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.InquiryDetailOcs;
import valid.uph.payment.entity.InquiryDetailOcsId;

/**
 * Repository for InquiryDetailOcs entity.
 */
@Repository
public interface InquiryDetailOcsRepository 
    extends BaseRepository<InquiryDetailOcs, InquiryDetailOcsId> {

    // @Override
    @Query("""
        SELECT i FROM InquiryDetailOcs i WHERE i.studentId = :id
        """)
    List<InquiryDetailOcs> findByIdentity(String id);

    @Query(value = """
        SELECT * 
        FROM Inquiry_Detail_Ocs 
        WHERE 
            student_id = :studentId
            AND inquiry_id = :inquiryId
        """, nativeQuery = true)
    List<InquiryDetailOcs> getInquiryDetailByStudentInquiry(String studentId, String inquiryId);
}
