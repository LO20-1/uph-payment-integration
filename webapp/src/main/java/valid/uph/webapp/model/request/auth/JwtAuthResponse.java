package valid.uph.webapp.model.request.auth;

import lombok.Data;

@Data
public class JwtAuthResponse {
    private String accessToken;

    public JwtAuthResponse(String accessToken) {
        this.accessToken = accessToken;
    }
}