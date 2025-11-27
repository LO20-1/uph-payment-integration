package valid.uph.opcs.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import jakarta.persistence.UniqueConstraint;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "PS_U_SF_WP_PAYCHNL", schema = "SYSADM",
    uniqueConstraints = {
        @UniqueConstraint(name = "PS_U_SF_WP_PAYCHNL", columnNames = {"INSTITUTION", "CA_ID",
            "U_PAYMENT_CHANNEL", "ACTIVE_FLAG"})
    })
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class PsSfWpPayChannel {

    @Id
    @Column(name = "U_PAYMENT_CHANNEL", nullable = false)
    private Long paymentChannel;

    @Column(name = "INSTITUTION", nullable = false, length = 5)
    private String institution;

    @Column(name = "CA_ID", nullable = false, length = 10)
    private String caId;

    @Column(name = "CHANNEL_ID", nullable = false, length = 4)
    private String channelId;

    @Column(name = "DESCR254", nullable = false, length = 254)
    private String description;

    @Column(name = "ACTIVE_FLAG", nullable = false, length = 1)
    private String activeFlag;

    @Column(name = "SITEURL", nullable = false, length = 254)
    private String siteUrl;
}
