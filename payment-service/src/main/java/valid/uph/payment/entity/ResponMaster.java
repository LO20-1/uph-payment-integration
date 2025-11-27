package valid.uph.payment.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDateTime;
import lombok.Getter;
import lombok.Setter;

/**
 * Respon Master entity class.
 */
@Getter
@Setter
@Entity
@Table(name = "respon_master")
public class ResponMaster {

    @Id
    @Column(name = "Respon_Code", nullable = false, length = 3)
    private String responCode;

    @Column(name = "Respon_Description", length = 50)
    private String responDescription;

    @Column(name = "Used_By_Inquiry")
    private Boolean usedByInquiry;

    @Column(name = "Used_By_Payment")
    private Boolean usedByPayment;

    @Column(name = "Used_By_Reversal")
    private Boolean usedByReversal;

    @Column(name = "Input_By")
    private String inputBy;

    @Column(name = "Input_Date")
    private LocalDateTime inputDate;

    @Column(name = "Update_By")
    private LocalDateTime updateBy;

    @Column(name = "Update_Date")
    private LocalDateTime updateDate;
}
