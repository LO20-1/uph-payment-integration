package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.InquiryHeaderOcs2;

/**
 * Repository for InquiryHeaderOcs2 entity.
 */
@Repository
public interface InquiryHeaderOcs2Repository extends BaseRepository<InquiryHeaderOcs2, String> {

    @Query("""
        SELECT i FROM InquiryHeaderOcs2 i WHERE i.inquiryId = :id
        """)
    List<InquiryHeaderOcs2> findByIdentity(String id);
}
