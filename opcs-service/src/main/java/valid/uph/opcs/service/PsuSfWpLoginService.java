package valid.uph.opcs.service;

import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import valid.uph.opcs.repository.PsuSfWpLoginRepository;

@Service
@RequiredArgsConstructor
public class PsuSfWpLoginService {

    private final PsuSfWpLoginRepository repository;

    @Transactional
    public void updateLogin(String emplid, String ip, String sessionId, String status) {
        int updated = repository.updateLoginInfo(ip, sessionId, status, emplid);
        if (updated == 0) {
            throw new RuntimeException("User not found or not updated: " + emplid);
        }
    }
}
