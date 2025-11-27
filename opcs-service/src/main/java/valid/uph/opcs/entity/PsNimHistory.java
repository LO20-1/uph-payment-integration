package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * PS_U_NIM_HISTORY entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "PS_U_NIM_HISTORY", schema = "SYSADM")
public class PsNimHistory {

    @Id
    @Column(name = "BUSINESS_UNIT", nullable = false, length = 5)
    private String businessUnit;

    @Column(name = "FIRST_EMPLID", nullable = false, length = 11)
    private String firstEmplid;

    @Column(name = "U_RUN_NBR_ID", nullable = false, length = 11)
    private String nbrid;

    @Column(name = "PREV_EMPLID", nullable = false, length = 11)
    private String prevEmplid;

    @Column(name = "CURRENT_EMPLID", nullable = false, length = 11)
    private String currentEmplid;

    @Column(name = "CAMPUS_ID", nullable = false, length = 16)
    private String campusId;

    @Column(name = "LASTUPDDTTM")
    private LocalDateTime lastUpdDttm;

}
