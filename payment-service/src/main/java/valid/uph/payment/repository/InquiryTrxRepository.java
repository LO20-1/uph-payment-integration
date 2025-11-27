package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.InquiryTrx;

/**
 * Repository for InquiryTrx entity.
 */
@Repository
public interface InquiryTrxRepository extends BaseRepository<InquiryTrx, String> {

    @Query("""
        SELECT i FROM InquiryTrx i WHERE i.studentId = :id
        """)
    List<InquiryTrx> findByIdentity(String id);
}
