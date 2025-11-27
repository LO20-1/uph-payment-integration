package valid.uph.webapp.service.setupimpl;

import lombok.RequiredArgsConstructor;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jxls.transform.poi.JxlsPoiTemplateFillerBuilder;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import valid.uph.webapp.model.dto.CaMasterDto;
import valid.uph.webapp.model.request.CaMasterFilterRequest;
import valid.uph.webapp.mapper.CaMasterMapper;
import valid.uph.webapp.model.CaMaster;
import valid.uph.webapp.repository.CaMasterRepository;
import valid.uph.webapp.service.SetupService;
import valid.uph.webapp.util.JxlsOutputStream;

@Service
@RequiredArgsConstructor
public class CaMasterService implements SetupService<CaMasterDto, CaMasterFilterRequest, String> {

    private final CaMasterRepository repository;
    private final CaMasterMapper mapper;
    
    @Override
    public Page<CaMasterDto> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDto);
    }

    public Page<CaMasterDto> findAdvanceFilter(
        Specification<CaMaster> spec,
        Pageable pageable
    ) {
       return repository.findAll(spec, pageable).map(mapper::toDto);
    }

    @Override
    public Page<CaMasterDto> findFiltered(CaMasterFilterRequest request, Pageable pageable) {
        return repository.getFiltered(request, pageable).map(mapper::toDto);
    }

    @Override
    public CaMasterDto findById(String caId) {
        return repository.findById(caId)
            .map(mapper::toDto)
            .orElseThrow(() -> new RuntimeException("CA Master not found"));
    }

    @Override
    public CaMasterDto save(CaMasterDto dto) {
        CaMaster entity = mapper.toEntity(dto);
        return mapper.toDto(repository.save(entity));
    }

    @Override
    public void delete(String caId) {
        repository.deleteById(caId);
    }

    @Override
    public InputStreamResource export(
        CaMasterFilterRequest request, 
        Pageable pageable) {

        Page<CaMasterDto> masterBanks = findFiltered(request, pageable);

        List<Map<String, Object>> listArea = masterBanks.getContent().stream().map(masterBank -> {
            Map<String, Object> formatted = new HashMap<>();
            formatted.put("id", masterBank.getCaId());
            formatted.put("shortName", masterBank.getShortName());
            formatted.put("fullName", masterBank.getFullName());
            formatted.put("provider", masterBank.getProviderId());
            formatted.put("rekeningNo", masterBank.getRekeningBank());
            formatted.put("beginEffectiveDate", masterBank.getBeginEffectiveDate() != null 
                ? masterBank.getBeginEffectiveDate()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) 
                : null);
            formatted.put("endEffectiveDate", masterBank.getEndEffectiveDate() != null 
                ? masterBank.getEndEffectiveDate()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) 
                : null);
            return formatted;
        }).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("masterBank", listArea);
        InputStreamResource file = null;
        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(
                            new ClassPathResource("template/MasterBankExportTemplate.xlsx")
                                .getInputStream())
                    .build().fill(data, jxlsOutput);
            file = new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
            return file;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file;
    }

    public InputStreamResource export(Page<CaMasterDto> masterBanks) {
        List<Map<String, Object>> listArea = masterBanks.getContent().stream().map(masterBank -> {
            Map<String, Object> formatted = new HashMap<>();
            formatted.put("id", masterBank.getCaId());
            formatted.put("shortName", masterBank.getShortName());
            formatted.put("fullName", masterBank.getFullName());
            formatted.put("provider", masterBank.getProviderId());
            formatted.put("rekeningNo", masterBank.getRekeningBank());
            formatted.put("beginEffectiveDate", masterBank.getBeginEffectiveDate() != null 
                ? masterBank.getBeginEffectiveDate()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) 
                : null);
            formatted.put("endEffectiveDate", masterBank.getEndEffectiveDate() != null 
                ? masterBank.getEndEffectiveDate()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) 
                : null);
            return formatted;
        }).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("masterBank", listArea);
        InputStreamResource file = null;
        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(
                            new ClassPathResource("template/MasterBankExportTemplate.xlsx")
                                .getInputStream())
                    .build().fill(data, jxlsOutput);
            file = new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
            return file;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file;
    }
}
