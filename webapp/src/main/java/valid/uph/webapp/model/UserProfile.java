package valid.uph.webapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import java.time.LocalDate;
import java.util.UUID;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Setter
@Getter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@Table(name = "user_profile")
public class UserProfile {

    @Id
    @GeneratedValue(strategy = GenerationType.AUTO) 
    @Column(name = "user_id", updatable = false, nullable = false)
    private UUID userId;

    @Column(name = "user_name", nullable = false)
    private String userName;

    @Column(name = "lowered_user_name", nullable = false)
    private String loweredUserName;

    @Column(name = "password", nullable = false)
    private String password;

    @Column(name = "password_salt", nullable = false)
    private String passwordSalt;

    @Column(name = "password_answer", nullable = false)
    private String passwordAnswer;

    @Column(name = "email")
    private String email;

    @Column(name = "lowered_email")
    private String loweredEmail;

    @Column(name = "password_question")
    private String passwordQuestion;

    @Column(name = "role_id")
    private Long roleId;

    @Column(name = "last_update")
    private LocalDate lastUpdate;

    @Column(name = "joined_date")
    private LocalDate joinedDate;
}

