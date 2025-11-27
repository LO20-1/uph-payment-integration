package valid.uph.opcs.entity;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDateTime;

@Entity
@Table(name = "ps_u_sf_wp_login")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class PsuSfWpLogin {

    @Id
    @Column(name = "EMPLID", length = 11)
    private String emplId;

    @Column(name = "LOGIPADDRESS", length = 50)
    private String logIpAddress;

    @Column(name = "U_SESSION_ID", length = 50)
    private String sessionId;

    @Column(name = "U_LOGIN_STATUS", length = 1)
    private String loginStatus;

    @Column(name = "DATETIME_CREATED")
    private LocalDateTime datetimeCreated;

    @Column(name = "DATETIME_UPDATED")
    private LocalDateTime datetimeUpdated;
}
