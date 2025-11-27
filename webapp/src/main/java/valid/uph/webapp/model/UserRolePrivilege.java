package valid.uph.webapp.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.IdClass;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import valid.uph.webapp.model.id.UserRolePrivilegeId;

@Entity
@Table(name = "user_role_privilege")
@Getter
@Setter
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
@IdClass(UserRolePrivilegeId.class)
public class UserRolePrivilege {
    @Id
    @Column(name = "role_id", nullable = false)
    private Long roleId;

    @Id
    @Column(name = "privilege_menu_id", nullable = false)
    private Long privilegeMenuId;
}