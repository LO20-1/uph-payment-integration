package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * CA_Master entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "CA_Master")
@IdClass(CaMasterId.class)
public class CaMaster {

    @Id
    @Column(name = "CA_ID", length = 10, nullable = false
        , columnDefinition = "varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String caId;

    @Column(name = "Short_Name", length = 10
        , columnDefinition = "varchar(10) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String shortName;

    @Column(name = "Full_Name", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String fullName;

    @Column(name = "Provider_ID", length = 3, nullable = false
        , columnDefinition = "varchar(3) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String providerId;

    @Column(name = "Sending_Time_Recap")
    private LocalDateTime sendingTimeRecap;

    @Column(name = "Folder_Recap", length = 50
        , columnDefinition = "varchar(50) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String folderRecap;

    @Column(name = "Recap_File_Name", length = 30
        , columnDefinition = "varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String recapFileName;

    @Column(name = "Rekening_Bank", length = 30
        , columnDefinition = "varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String rekeningBank;

    @Column(name = "Urut_Cicil", length = 2
        , columnDefinition = "varchar(2) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String urutCicil;

    @Id
    @Column(name = "Begin_Effective_Date", nullable = false)
    private LocalDateTime beginEffectiveDate;

    @Id
    @Column(name = "End_Effective_Date", nullable = false)
    private LocalDateTime endEffectiveDate;

    @Column(name = "Input_By", length = 30
        , columnDefinition = "varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String inputBy;

    @Column(name = "Input_Date")
    private LocalDateTime inputDate;

    @Column(name = "Update_By", length = 30
        , columnDefinition = "varchar(30) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String updateBy;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;

    @Column(name = "Sofi_code", length = 15
        , columnDefinition = "varchar(15) COLLATE SQL_Latin1_General_CP1_CI_AS")
    private String sofiCode;
}
