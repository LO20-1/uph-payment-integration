package valid.uph.payment.repository;

import java.time.LocalDateTime;
import java.util.List;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;
import valid.uph.payment.entity.InquiryLog;

/**
 * Repository for InquiryLog entity.
 */
@Repository
public interface InquiryLogRepository extends BaseRepository<InquiryLog, Long> {

    @Query("""
        SELECT i FROM InquiryLog i WHERE i.inquiryLogId = :id
        """)
    List<InquiryLog> findByIdentity(Long id);

    @Query(value = """
        SELECT i.*
            FROM Inquiry_Log i
        WHERE i.Student_Id = :studentId
            AND i.Inquiry_Id = :inquiryId
        AND i.Event_Name = :eventName
        """, nativeQuery = true)
    List<InquiryLog> findOngoing(@Param("studentId") String studentId,
                                 @Param("inquiryId") String inquiryId,
                                 @Param("eventName") String eventName);

    @Modifying
    @Query(value = """
            UPDATE Inquiry_Log
            SET Inquiry_Id = NULL
            WHERE Student_Id = :studentId
              AND Inquiry_Id = :inquiryId
              AND Event_Name = :eventName
        """, nativeQuery = true)
    void clearOngoingInquiryLogs(@Param("studentId") String studentId,
                                 @Param("inquiryId") String inquiryId,
                                 @Param("eventName") String eventName);

    @Modifying
    @Query(value = """
            INSERT INTO Inquiry_Log (Student_Id, Inquiry_Id, Event_Name, Time_Event)
            VALUES (:studentId, :inquiryId, :eventName, :inquiryDate)
        """, nativeQuery = true)
    void insertOutgoingInquiryLog(@Param("studentId") String studentId,
                                  @Param("inquiryId") String inquiryId,
                                  @Param("eventName") String eventName,
                                  @Param("inquiryDate") LocalDateTime inquiryDate);
}
