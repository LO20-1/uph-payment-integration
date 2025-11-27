package valid.uph.webapp.service.setupimpl;

import lombok.RequiredArgsConstructor;

import org.jxls.transform.poi.JxlsPoiTemplateFillerBuilder;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import valid.uph.webapp.mapper.UphAreaMasterMapper;
import valid.uph.webapp.model.UphAreaMaster;
import valid.uph.webapp.model.dto.UphAreaMasterDto;
import valid.uph.webapp.model.request.UphAreaMasterFilterRequest;
import valid.uph.webapp.repository.UphAreaMasterRepository;
import valid.uph.webapp.service.SetupService;
import valid.uph.webapp.util.JxlsOutputStream;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class UphAreaMasterService implements SetupService<UphAreaMasterDto, UphAreaMasterFilterRequest, String> {

    private final UphAreaMasterRepository repository;
    private final UphAreaMasterMapper mapper;

    @Override
    public Page<UphAreaMasterDto> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDto);
    }

    public Page<UphAreaMasterDto> findAdvanceFilter(
        Specification<UphAreaMaster> spec,
        Pageable pageable
    ) {
       return repository.findAll(spec, pageable).map(mapper::toDto);
    }

    @Override
    public Page<UphAreaMasterDto> findFiltered(UphAreaMasterFilterRequest filterRequest, Pageable pageable) {
        return repository.getFiltered(filterRequest, pageable).map(mapper::toDto);
    }

    @Override
    public UphAreaMasterDto findById(String id) {
        return repository.findById(id).map(mapper::toDto).orElseThrow();
    }

    @Override
    public UphAreaMasterDto save(UphAreaMasterDto dto) {
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }
    

    @Override
    public InputStreamResource export(UphAreaMasterFilterRequest filterRequest, Pageable pageable) {

        Page<UphAreaMasterDto> masterAreas = findFiltered(filterRequest, pageable);

        List<Map<String, Object>> listArea = masterAreas.getContent().stream().map(masterArea -> {
            Map<String, Object> formatted = new HashMap<>();
            formatted.put("areaCode", masterArea.getAreaCode());
            formatted.put("areaName", masterArea.getAreaName());
            formatted.put("beginEffectiveDate", masterArea.getBeginEffectiveDate() != null 
                ? masterArea.getBeginEffectiveDate()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) 
                : null);
            formatted.put("endEffectiveDate", masterArea.getEndEffectiveDate() != null 
                ? masterArea.getEndEffectiveDate()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) 
                : null);
            return formatted;
        }).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("masterArea", listArea);
        InputStreamResource file = null;
        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(
                            new ClassPathResource("template/MasterAreaExportTemplate.xlsx")
                                .getInputStream())
                    .build().fill(data, jxlsOutput);
            file = new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
            return file;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file;
    }

    public InputStreamResource export(Page<UphAreaMasterDto> masterAreas) {
        List<Map<String, Object>> listArea = masterAreas.getContent().stream().map(masterArea -> {
            Map<String, Object> formatted = new HashMap<>();
            formatted.put("areaCode", masterArea.getAreaCode());
            formatted.put("areaName", masterArea.getAreaName());
            formatted.put("beginEffectiveDate", masterArea.getBeginEffectiveDate() != null 
                ? masterArea.getBeginEffectiveDate()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) 
                : null);
            formatted.put("endEffectiveDate", masterArea.getEndEffectiveDate() != null 
                ? masterArea.getEndEffectiveDate()
                    .format(DateTimeFormatter.ofPattern("dd-MM-yyyy")) 
                : null);
            return formatted;
        }).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("masterArea", listArea);
        InputStreamResource file = null;
        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(
                            new ClassPathResource("template/MasterAreaExportTemplate.xlsx")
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
