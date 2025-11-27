package valid.uph.webapp.model.dto.projection;

import java.time.LocalDate;
import java.util.UUID;

public interface UserProfileViewProjection {
    UUID getUserId();

    String getUsername();

    String getLoweredUserName();

    String getRoles();

    String getEmail();

    String getPassword();

    String getPasswordQuestion();

    String getPasswordAnswer();

    LocalDate getJoinedDate();

    LocalDate getLastUpdate();
}
