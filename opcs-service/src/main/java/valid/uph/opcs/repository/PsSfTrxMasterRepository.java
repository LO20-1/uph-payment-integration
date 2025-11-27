package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsSfTrxMaster;
import valid.uph.opcs.entity.TransactionMasterProjection;

/**
 * Repository for PsSfTrxMaster entity.
 */
@Repository
public interface PsSfTrxMasterRepository extends BaseRepository<PsSfTrxMaster, String> {

    @Override
    @Query(value = "SELECT * FROM PS_U_SF_TRX_MASTER  WHERE TRANSACTION_ID = :trxId", nativeQuery = true)
    List<PsSfTrxMaster> findByIdentity(@Param("trxId") String trxId);

    @Query(value = """
                SELECT a.BUSINESS_UNIT AS businessUnit,
                a.CA_ID AS caId,
                a.EMPLID AS emplid,
                a.U_PAYMTHD_CATEGORY AS paymentMethodCategory,
                a.U_PAYMTHD_ID AS paymentMethodId,
                a.CATEGORY_CD2 AS categoryCd2,
                descr.descr100 AS description
        FROM SYSADM.PS_U_SF_TRX_MASTER a
        JOIN sysadm.PS_U_SF_WP_MTHDMST descr
            on a.business_unit = descr.institution
            and a.ca_id = descr.ca_id
            and a.u_payment_channel = descr.u_payment_channel
            and a.u_paymthd_category = descr.u_paymthd_category
            and a.u_paymthd_id = descr.u_paymthd_id
        WHERE a.TRANSACTION_ID = :trxId
        """, nativeQuery = true)
    List<TransactionMasterProjection> findTransactionMaster(@Param("trxId") String trxId);
}
