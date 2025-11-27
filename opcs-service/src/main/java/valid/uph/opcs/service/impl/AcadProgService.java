package valid.uph.opcs.service.impl;

import lombok.RequiredArgsConstructor;
import valid.uph.opcs.repository.PsAcadProgTblRepository;   
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AcadProgService {

    private final PsAcadProgTblRepository repository;

    public String getLatestDescr(String acadProg, String institution) {
        String descr = repository.findLatestDescrByAcadProg(acadProg, institution);
        return descr != null ? descr : "";
    }
}
