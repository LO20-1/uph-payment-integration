package valid.uph.webapp.service;

import java.time.LocalDate;
import java.util.Optional;
import java.util.UUID;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import valid.uph.webapp.model.UserProfile;
import valid.uph.webapp.model.dto.projection.UserProfileViewSafeProjection;
import valid.uph.webapp.model.request.auth.RegisterDto;
import valid.uph.webapp.model.request.auth.UpdateUserDto;
import valid.uph.webapp.repository.UserProfileRepository;

@Service
@RequiredArgsConstructor
public class UserProfileService {

    private final UserProfileRepository userProfileRepository;
    private final PasswordEncoder passwordEncoder;

    public Page<UserProfileViewSafeProjection> getAllProfiles(Pageable pageable) {
        return userProfileRepository.getPaged(pageable);
    }

    public UserProfile register(RegisterDto registerDto) {

        UserProfile user = new UserProfile();
        user.setUserName(registerDto.getUsername());
        user.setLoweredUserName(registerDto.getUsername().toLowerCase());
        user.setPassword(passwordEncoder.encode(registerDto.getPassword()));
        user.setPasswordSalt(passwordEncoder.encode(UUID.randomUUID().toString()));
        user.setEmail(registerDto.getEmail());
        user.setLoweredEmail(registerDto.getEmail().toLowerCase());
        user.setPasswordQuestion(registerDto.getPasswordQuestion());
        user.setPasswordAnswer(passwordEncoder.encode(registerDto.getPasswordAnswer()));
        user.setRoleId(registerDto.getRoleId());
        user.setJoinedDate(LocalDate.now());
        user.setLastUpdate(LocalDate.now());

        userProfileRepository.save(user);

        return user;
    }

    public Optional<UserProfileViewSafeProjection> updateUser(UUID userId,
                                                              UpdateUserDto request) {
        Optional<UserProfile> fetched = userProfileRepository.findById(userId);

        UserProfile existing = fetched.get();

        existing.setUserName(request.getUsername());
        existing.setLoweredUserName(request.getUsername().toLowerCase());
        existing.setEmail(request.getEmail());
        existing.setLoweredEmail(request.getEmail().toLowerCase());
        existing.setRoleId(request.getRoleId());
        existing.setLastUpdate(LocalDate.now());

        if (request.getPassword() != null) {
            String newSalt = UUID.randomUUID().toString();
            existing.setPasswordSalt(passwordEncoder.encode(newSalt));

            existing.setPassword(passwordEncoder.encode(request.getPassword()));
        }
        if (request.getPasswordQuestion() != null) {
            existing.setPasswordQuestion(request.getPasswordQuestion());
        }
        if (request.getPasswordAnswer() != null) {
            existing.setPasswordAnswer(passwordEncoder.encode(request.getPasswordAnswer()));
        }

        userProfileRepository.save(existing);

        return userProfileRepository.findByUserId(userId);
    }

    public void deleteUser(UUID userId) {
        userProfileRepository.deleteById(userId);
    }

    public Optional<UserProfileViewSafeProjection> getUserById(UUID userId) {
        return userProfileRepository.findByUserId(userId);
    }

    public Boolean isUserExisted(RegisterDto dto) {
        return userProfileRepository.existsByUserNameOrEmail(dto.getUsername(), dto.getEmail());
    }
}
