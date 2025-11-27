package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsSfVendorMst;

/**
 * Repository for PsWpSuspect entity.
 */
@Repository
public interface PsSfVendorMstRepository extends BaseRepository<PsSfVendorMst, String> {

    @Override
    @Query("SELECT distinct p FROM PsSfVendorMst p WHERE p.caId = :caId")
    List<PsSfVendorMst> findByIdentity(@Param("caId") String caId);

    @Query(value = """
            select b.*
                from sysadm.PS_U_SF_CA_ID a
            inner join sysadm.PS_U_SF_VENDOR_MST b
                on a.institution = b.institution and a.ca_id = b.ca_id
            where a.institution = :institution and a.bank_nm = :bank
        """, nativeQuery = true)
    List<PsSfVendorMst> findSharedKey(@Param("institution") String institution,
                                      @Param("bank") String bank);

    @Query(value = """
        SELECT *
            FROM SYSADM.PS_U_SF_VENDOR_MST
        WHERE INSTITUTION = :inst
        AND CA_ID = :caid AND
        ACTIVE_FLAG = :flag
        """, nativeQuery = true)
    PsSfVendorMst findRedirectKey(@Param("inst") String institution,
                                  @Param("caid") String caId,
                                  @Param("flag") String flag);
}
