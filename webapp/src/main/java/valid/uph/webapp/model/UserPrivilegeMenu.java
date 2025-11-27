package valid.uph.webapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.webapp.model.id.UserPrivilegeMenuId;

@Entity
@Table(name = "user_privilege_menu")
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(UserPrivilegeMenuId.class)
public class UserPrivilegeMenu {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "privilege_menu_id")
    private Long privilegeMenuId;

    @Id
    @Column(name = "privilege_id", nullable = false)
    private Long privilegeId;

    @Column(name = "privilege_menu_name", nullable = false)
    private String privilegeMenuName;
}
