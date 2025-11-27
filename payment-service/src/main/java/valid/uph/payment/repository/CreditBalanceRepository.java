package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import valid.uph.payment.entity.CreditBalance;
import valid.uph.payment.entity.CreditBalanceId;

/**
 * Repository implementation for CreditBalanceRepository.
 */
public interface CreditBalanceRepository 
    extends BaseRepository<CreditBalance, CreditBalanceId> {

    // @Override
    @Query("SELECT c FROM CreditBalance c WHERE c.inquiryId = :inquiryId")
    List<CreditBalance> findByIdentity(@Param("inquiryId") String inquiryId);
}
