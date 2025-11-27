package valid.uph.payment.service.entity;

import java.util.List;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import valid.uph.payment.entity.BlokKdPiutang;
import valid.uph.payment.repository.BlokKdPiutangRepository;

@Service
@RequiredArgsConstructor
public class BlokKdPiutangService {

    private static final Logger logger = LoggerFactory.getLogger(BlokKdPiutangService.class);
    private final BlokKdPiutangRepository blokKdPiutangRepository;

    public List<BlokKdPiutang> findByIdentity(String itemType) {
        List<BlokKdPiutang> exists = blokKdPiutangRepository.findByIdentity(itemType);
        return exists;
    }
}
