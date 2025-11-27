package valid.uph.webapp.service.auth;

import jakarta.servlet.http.HttpServletRequest;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import valid.uph.webapp.model.UserProfile;
import valid.uph.webapp.model.request.auth.ForgotPasswordRequestDto;
import valid.uph.webapp.model.request.auth.JwtAuthResponse;
import valid.uph.webapp.model.request.auth.LoginDto;
import valid.uph.webapp.model.request.auth.ResetPasswordDto;
import valid.uph.webapp.repository.UserProfileRepository;
import valid.uph.webapp.util.JwtTokenProvider;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final AuthenticationManager authenticationManager;
    private final UserProfileRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtTokenProvider tokenProvider;
    private final TokenBlacklistService tokenBlacklistService;

    public JwtAuthResponse login(LoginDto loginDto) {
        Authentication authentication = authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                loginDto.getUsername().toLowerCase(),
                loginDto.getPassword()
            )
        );

        SecurityContextHolder.getContext().setAuthentication(authentication);
        String token = tokenProvider.generateToken(authentication);
        return new JwtAuthResponse(token);
    }

    public String forgotPassword(ForgotPasswordRequestDto request) {
        UserProfile user = userRepository.findByLoweredUserName(request.getUsername().toLowerCase())
            .orElseThrow(() -> new RuntimeException("User not found"));

        if (!user.getPasswordQuestion().equals(request.getPasswordQuestion())) {
            throw new RuntimeException("Invalid password question");
        }

        if (!passwordEncoder.matches(request.getPasswordAnswer(), user.getPasswordAnswer())) {
            throw new RuntimeException("Invalid password answer");
        }

        return "Identity verified. Proceed to reset password.";
    }

    public String resetPassword(ResetPasswordDto resetPasswordDto) {
        UserProfile user = userRepository.findByLoweredUserName(resetPasswordDto.getUsername().toLowerCase())
            .orElseThrow(() -> new RuntimeException("User not found"));

        user.setPassword(passwordEncoder.encode(resetPasswordDto.getNewPassword()));
        user.setPasswordSalt(passwordEncoder.encode(UUID.randomUUID().toString()));
        user.setLastUpdate(LocalDate.now());
        userRepository.save(user);

        return "Password reset successfully";
    }

    public Map<String, Object> logout(HttpServletRequest request) {
        Map<String, Object> response = new HashMap<>();

        String token = tokenProvider.getJwtFromRequest(request);

        if (token == null || token.isBlank()) {
            response.put("success", false);
            response.put("message", "No token found in request");
            return response;
        }

        if (tokenBlacklistService.isTokenBlacklisted(token)) {
            response.put("success", false);
            response.put("message", "Token already invalidated");
            return response;
        }

        tokenBlacklistService.blacklistToken(token);
        SecurityContextHolder.clearContext();

        response.put("success", true);
        response.put("message", "Logout successful");
        return response;
    }
}