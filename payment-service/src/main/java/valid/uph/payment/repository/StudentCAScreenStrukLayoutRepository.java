package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.StudentCAScreenStrukLayout;
import valid.uph.payment.model.dto.key.StudentCaScreenStrukLayoutKey;

/**
 * Repository for ScreenLayoutMaster entity.
 */
@Repository
public interface StudentCAScreenStrukLayoutRepository
    extends BaseRepository<StudentCAScreenStrukLayout, StudentCaScreenStrukLayoutKey> {

    @Query("""
        SELECT s FROM StudentCAScreenStrukLayout s WHERE s.id.caId = :id
        """)
    List<StudentCAScreenStrukLayout> findByIdentity(String id);

    @Query("""
        SELECT st FROM StudentCAScreenStrukLayout st
        WHERE st.id.studentTypeId = :studentTypeId
        AND st.id.caId = :caId
        AND ((:areaCode IS NULL) OR st.id.areaCode = :areaCode)
        AND CURRENT_TIMESTAMP BETWEEN st.beginEffectiveDate AND st.endEffectiveDate
        """)
    List<StudentCAScreenStrukLayout> findByTypeAndCaId(
        @Param("studentTypeId") String studentTypeId,
        @Param("caId") String caId,
        @Param("areaCode") String areaCode
    );

    @Query(value = """
        SELECT ISNULL((
            SELECT TOP 1
                Struk_Layout_ID
            FROM 
                Student_CA_Screen_Struk_Layout st
            WHERE 
                st.ca_Id = :caId
                AND st.Student_Type_Id = :studentTypeId 
                AND (:areaCode IS NULL OR st.area_Code = :areaCode)
                AND GETDATE() BETWEEN st.begin_Effective_Date AND st.end_Effective_Date
        ), -1)
        """, nativeQuery = true)
    int findByCaIdAndAreaCode(
        @Param("studentTypeId") String studentTypeId,
        @Param("caId") String caId,
        @Param("areaCode") String areaCode
    );
}
