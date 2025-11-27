package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.opcs.entity.PsWpSuspect;
import valid.uph.opcs.entity.SuspectProjection;

/**
 * Repository for PsWpSuspect entity.
 */
@Repository
public interface PsWpSuspectRepository extends BaseRepository<PsWpSuspect, Long> {

    @Override
    @Query("SELECT distinct p FROM PsWpSuspect p WHERE p.logId = :logId")
    List<PsWpSuspect> findByIdentity(@Param("logId") Long logId);

    @Query(value = """
        select x.*
          from (select rownum as rown,
                       a.INSTITUTION as institution,
                       a.CA_ID as caId,
                       a.EMPLID as emplid,
                       a.TRANSACTION_ID as transactionId,
                       a.U_SESSION_ID as sessionId,
                       a.U_PAYMENT_CHANNEL as paymentChannel,
                       a.CHANNEL_ID as channelId,
                       a.U_CAID as ucaId
                  from (select distinct a.INSTITUTION,
                                        a.CA_ID,
                                        a.EMPLID,
                                        a.TRANSACTION_ID,
                                        b.U_SESSION_ID,
                                        b.U_PAYMENT_CHANNEL,
                                        c.CHANNEL_ID,
                                        e.U_CAID,
                                        a.datetime_created
                          from SYSADM.PS_U_WP_SUSPECT a
                          join SYSADM.PS_U_SF_TRX_DOKU b
                            on a.TRANSACTION_ID = b.TRANSACTION_ID
                          join SYSADM.PS_U_SF_WP_PAYCHNL c
                            on a.CA_ID = c.CA_ID
                           and b.U_PAYMENT_CHANNEL = c.U_PAYMENT_CHANNEL
                          join SYSADM.PS_U_SF_TRX_MASTER d
                            on a.TRANSACTION_ID = d.TRANSACTION_ID
                          join (select *
                                 from SYSADM.PS_U_SF_WP_MTHDDET e
                                where e.effdt = (
                                    select max(e1.effdt)
                                      from SYSADM.PS_U_SF_WP_MTHDDET e1
                                     where e1.u_paymthd_id = e.u_paymthd_id
                                )) e
                            on d.U_PAYMTHD_ID = e.U_PAYMTHD_ID
                         where (a.descr like '%Payment' or a.descr like '%Error')
                           and not exists (
                              select ref1_descr
                                from SYSADM.ps_payment_tbl x
                               where x.common_id = a.emplid
                                 and x.ref1_descr = a.TRANSACTION_ID
                           )
                           and a.datetime_created >= sysdate - 2
                         order by a.datetime_created
              ) a
          ) x
        """, nativeQuery = true)
    List<SuspectProjection> findSuspect();
}
