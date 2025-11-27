package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.TrxTypeMaster;
import valid.uph.payment.entity.TrxTypeMasterId;

/**
 * Repository for TrxTypeMaster entity.
 */
@Repository
public interface TrxTypeMasterRepository extends BaseRepository<TrxTypeMaster, TrxTypeMasterId> {

    // @Override
    @Query("""
        SELECT t FROM TrxTypeMaster t WHERE t.trxTypeId = :id
        """)
    List<TrxTypeMaster> findByIdentity(String id);

    @Query("SELECT tt FROM TrxTypeMaster tt " +
        "WHERE SUBSTRING(:studentId, 1, 3) = tt.trxTypeId " +
        "AND CURRENT_DATE BETWEEN tt.beginEffectiveDate AND tt.endEffectiveDate")
    TrxTypeMaster getTrxTypeId(@Param("studentId") String studentId);

}
