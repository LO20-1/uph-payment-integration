package valid.uph.webapp.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ca_master")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class CaMaster {

    @Id
    @Column(name = "CA_ID")
    private String caId;

    @Column(name = "Short_Name")
    private String shortName;

    @Column(name = "Full_Name")
    private String fullName;

    @Column(name = "Provider_ID")
    private String providerId;

    @Column(name = "Sending_Time_Recap")
    private LocalDateTime sendingTimeRecap;

    @Column(name = "Folder_Recap")
    private String folderRecap;

    @Column(name = "Recap_File_Name")
    private String recapFileName;

    @Column(name = "Rekening_Bank")
    private String rekeningBank;

    @Column(name = "Urut_Cicil")
    private String urutCicil;

    @Column(name = "Begin_Effective_Date")
    private LocalDateTime beginEffectiveDate;

    @Column(name = "End_Effective_Date")
    private LocalDateTime endEffectiveDate;

    @Column(name = "Input_By")
    private String inputBy;

    @Column(name = "Input_Date")
    private LocalDateTime inputDate;

    @Column(name = "Update_By")
    private String updateBy;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;

    @Column(name = "Sofi_code")
    private String sofiCode;
} 