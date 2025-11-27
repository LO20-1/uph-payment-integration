package valid.uph.webapp.service.auth;

import io.jsonwebtoken.Claims;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Service;
import valid.uph.webapp.util.JwtTokenProvider;

@Service
public class TokenBlacklistService {

    // store token -> expiration time
    private final Map<String, Long> blacklistedTokens = new ConcurrentHashMap<>();
    private final JwtTokenProvider tokenProvider;

    public TokenBlacklistService(JwtTokenProvider tokenProvider) {
        this.tokenProvider = tokenProvider;
    }

    public void blacklistToken(String token) {
        Claims claims = tokenProvider.getClaimsFromToken(token);
        long expiration = claims.getExpiration().getTime();
        long now = System.currentTimeMillis();

        // Only store if token hasn't expired yet
        if (expiration > now) {
            blacklistedTokens.put(token, expiration);
        }
    }

    public boolean isTokenBlacklisted(String token) {
        Long expiration = blacklistedTokens.get(token);
        if (expiration == null) {
            return false;
        }

        // auto-cleanup if expired
        if (expiration < System.currentTimeMillis()) {
            blacklistedTokens.remove(token);
            return false;
        }

        return true;
    }

    // Optional: scheduled cleanup every hour
    @Scheduled(fixedRate = 60 * 60 * 1000) // 1h
    public void cleanupExpiredTokens() {
        long now = System.currentTimeMillis();
        blacklistedTokens.entrySet().removeIf(entry -> entry.getValue() < now);
    }
}
