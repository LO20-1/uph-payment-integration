package valid.uph.payment.repository;

import java.util.List;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.StudentTypeMaster;

/**
 * Repository for StudentTypeMaster entity.
 */
@Repository
public interface StudentTypeMasterRepository extends BaseRepository<StudentTypeMaster, String> {

    // @Override
    @Query("""
        SELECT s FROM StudentTypeMaster s WHERE s.studentTypeId = :id
        """)
    List<StudentTypeMaster> findByIdentity(Short id);

    @Query("""
        SELECT st FROM StudentTypeMaster st
        WHERE st.studentTypeName = :typeName
        AND CURRENT_DATE BETWEEN st.beginEffectiveDate AND st.endEffectiveDate
        """)
    List<StudentTypeMaster> findByTypeName(@Param("typeName") String typeName);

    @Query("""
        SELECT st FROM StudentTypeMaster st
        WHERE st.studentTypeName LIKE :typeName
        AND (:checkLifeYear IS NULL OR st.checkLifeYearEntry = :checkLifeYear)
        AND ((:thnAkd IS NULL OR :thnMasuk IS NULL) OR st.lifeYearEntry = :thnAkd - :thnMasuk)
        AND CURRENT_DATE BETWEEN st.beginEffectiveDate AND st.endEffectiveDate
        """)
    StudentTypeMaster findByTypeNameAndLifeYear(@Param("typeName") String typeName,
                                                @Param("checkLifeYear") Boolean checkLifeYear,
                                                @Param("thnAkd") Long thnAkd,
                                                @Param("thnMasuk") Long thnMasuk);

    @Query("""
        SELECT st FROM StudentTypeMaster st
        WHERE st.studentTypeName LIKE :typeName
          AND (:checkLifeYear IS NULL OR st.checkLifeYearEntry = :checkLifeYear)
          AND ((:thnAkd IS NULL OR :thnMasuk IS NULL OR :checkLifeYear IS NULL) OR 
               (st.checkLifeYearEntry = true AND st.lifeYearEntry = :thnAkd - :thnMasuk))
          AND CURRENT_DATE BETWEEN st.beginEffectiveDate AND st.endEffectiveDate
        """)
    StudentTypeMaster findForInquiry(
        @Param("typeName") String typeName,
        @Param("checkLifeYear") Boolean checkLifeYear,
        @Param("thnAkd") Long thnAkd,
        @Param("thnMasuk") Long thnMasuk
    );

    @Query(value = """
        SELECT * 
        FROM Student_Type_Master
        WHERE 
            Student_Type_Name LIKE 'MAHASISWA%'
            AND (
                Check_Life_Year_Entry = 1 
                AND Life_Year_Entry = CAST(:thnAkd AS NUMERIC(4)) - CAST(:thnMsk AS NUMERIC(4))
            )
            AND GETDATE() BETWEEN Begin_Effective_Date AND End_Effective_Date;
        """, nativeQuery = true)
    StudentTypeMaster findStudentTypeMasterForMahasiswa(
        @Param("thnAkd") String thnAkd,
        @Param("thnMsk") String thnMsk
    );

    @Query(value = """ 
        SELECT * 
        FROM Student_Type_Master
        WHERE 
            Student_Type_Name LIKE 'CAMA'
            AND GETDATE() BETWEEN Begin_Effective_Date AND End_Effective_Date;
        """, nativeQuery = true)
    StudentTypeMaster findStudentTypeMasterForCama();
}
