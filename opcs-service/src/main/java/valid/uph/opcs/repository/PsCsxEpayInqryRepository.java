package valid.uph.opcs.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import valid.uph.opcs.entity.CsxInquiryProjection;
import valid.uph.opcs.entity.PsCsxEpayInqry;

public interface PsCsxEpayInqryRepository extends BaseRepository<PsCsxEpayInqry, String> {

    @Override
    @Query("SELECT p FROM PsCsxEpayInqry p WHERE p.emplid = :emplid")
    List<PsCsxEpayInqry> findByIdentity(@Param("emplid") String emplid);

    @Query(value = """
        SELECT x.emplid AS emplid,
               x.campus_id AS campusId,
               x.name AS name,
               x.acad_career AS acadCareer,
               x.intake_year AS intakeYear,
               x.item_term AS itemTerm,
               x.account_nbr AS accountNbr,
               x.due_dt AS dueDt,
               x.current_term AS currentTerm,
               x.current_year AS currentYear,
               x.account_nbr_1 AS accountNbr1,
               y.item_amt AS itemAmt,
               y.applied_amt AS appliedAmt,
               y.account_balance AS accountBalance,
               x.due_amt AS dueAmt,
               x.item_amt_1 AS itemAmt1
        FROM SYSADM.PS_CSX_EPAYINQUIRY x
        INNER JOIN SYSADM.PS_CSX_EPAY_VW y ON x.EMPLID = y.EMPLID
        WHERE x.emplid = :emplid
        AND x.account_nbr = y.account_nbr
        AND y.applied_amt IS NOT NULL
        """, nativeQuery = true)
    List<CsxInquiryProjection> findCreditByEmplid(@Param("emplid") String emplid);
}
