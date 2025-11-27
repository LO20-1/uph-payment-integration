package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.StrukLayoutMaster;
import valid.uph.payment.entity.UPHAreaMaster;

/**
 * Repository for UspPaymentEpaymentOcsModif entity.
 */
@Repository
public interface UspPaymentEpaymentOcsModifRepository extends BaseRepository<UPHAreaMaster, String> {
    @Query("SELECT s FROM StrukLayoutMaster s WHERE s.strukLayoutId = :strukLayoutId AND s.kdPiut <> 'FORM'")
    List<StrukLayoutMaster> findByStrukLayoutIdExcludingForm(@Param("strukLayoutId") int strukLayoutId);

}