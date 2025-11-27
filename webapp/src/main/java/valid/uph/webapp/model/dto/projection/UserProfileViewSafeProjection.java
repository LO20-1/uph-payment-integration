package valid.uph.webapp.model.dto.projection;

import java.time.LocalDate;
import java.util.UUID;

public interface UserProfileViewSafeProjection {
    UUID getUserId();

    String getUsername();

    String getRoleId();

    String getLoweredUserName();

    String getRoles();

    String getEmail();

    LocalDate getJoinedDate();

    LocalDate getLastUpdate();
}
