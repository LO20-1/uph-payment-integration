package valid.uph.opcs.controller;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import lombok.RequiredArgsConstructor;
import valid.uph.opcs.model.dto.LogoutSessionDto;
import valid.uph.opcs.service.PsuSfWpLoginService;

@RestController
@RequestMapping("/api/session")
@RequiredArgsConstructor
public class PsuSfWpLoginController {

    private final PsuSfWpLoginService service;

    @PostMapping("/logout")
    public ResponseEntity<String> updateLogin(@RequestBody LogoutSessionDto request) {
        try {
            service.updateLogin(request.getEmplid(), request.getIpAddress(), request.getSessionId(), request.getLoginStatus());
            return ResponseEntity.ok("Updated successfully");
        } catch (RuntimeException e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
}
