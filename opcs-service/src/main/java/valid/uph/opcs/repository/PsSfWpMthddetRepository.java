package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsSfWpMthddet;

@Repository
public interface PsSfWpMthddetRepository extends BaseRepository<PsSfWpMthddet, String> {

    @Override
    @Query("SELECT distinct p FROM PsSfWpMthddet p WHERE p.paymentMethodId = :paymentMethodId")
    List<PsSfWpMthddet> findByIdentity(@Param("paymentMethodId") String paymentMethodId);

    @Query("""
        SELECT p FROM PsSfWpMthddet p
        WHERE p.effectiveDate = (
            SELECT MAX(p2.effectiveDate) 
            FROM PsSfWpMthddet p2 
            WHERE p2.paymentMethodId = p.paymentMethodId
        )
        AND p.effectiveStatus = :flag 
        AND p.paymentMethodId = :paymentMethodId
        """)
    List<PsSfWpMthddet> findByPaymentMethodId(@Param("flag") String flag,
                                              @Param("paymentMethodId") String paymentMethodId);
}
