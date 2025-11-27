package valid.uph.webapp.controller;

import lombok.RequiredArgsConstructor;
import valid.uph.webapp.service.ChannelMasterService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/channel-master")
@RequiredArgsConstructor
public class ChannelMasterController {

    private final ChannelMasterService service;

    @GetMapping("/channel-codes")
    public ResponseEntity<List<String>> getChannelCodes() {
        return ResponseEntity.ok(service.getAllChannelCodes());
    }
}

