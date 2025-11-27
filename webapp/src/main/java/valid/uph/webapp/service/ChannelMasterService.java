package valid.uph.webapp.service;

import lombok.RequiredArgsConstructor;
import valid.uph.webapp.repository.ChannelMasterRepository;

import org.springframework.stereotype.Service;


import java.util.List;

@Service
@RequiredArgsConstructor
public class ChannelMasterService {

    private final ChannelMasterRepository repository;

    public List<String> getAllChannelCodes() {
        return repository.findAllChannelCodes();
    }
}
