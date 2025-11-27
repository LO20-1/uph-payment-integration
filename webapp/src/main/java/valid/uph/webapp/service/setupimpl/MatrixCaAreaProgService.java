package valid.uph.webapp.service.setupimpl;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;

import org.jxls.transform.poi.JxlsPoiTemplateFillerBuilder;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;
import jakarta.persistence.EntityNotFoundException;
import valid.uph.webapp.model.dto.MatrixCaAreaProgDto;
import valid.uph.webapp.model.MatrixCaAreaProg;
import valid.uph.webapp.model.request.MatrixCaAreaProgFilterRequest;
import valid.uph.webapp.model.key.MatrixCaAreaProgId;
import valid.uph.webapp.repository.MatrixCaAreaProgRepository;
import valid.uph.webapp.service.SetupService;
import valid.uph.webapp.util.JxlsOutputStream;
import valid.uph.webapp.mapper.MatrixCaAreaProgMapper;
import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Service
@RequiredArgsConstructor
public class MatrixCaAreaProgService implements SetupService<MatrixCaAreaProgDto, MatrixCaAreaProgFilterRequest, MatrixCaAreaProgId> {

    private final MatrixCaAreaProgRepository repository;
    private final MatrixCaAreaProgMapper mapper;

    @Override
    public Page<MatrixCaAreaProgDto> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDto);
    }

    @Override
    public Page<MatrixCaAreaProgDto> findFiltered(MatrixCaAreaProgFilterRequest filter, Pageable pageable) {
        if(filter.getField() == null) {
            filter.setField("");
        }
        filter.setField("%"+filter.getField()+"%");
        return repository.getFiltered(
            filter,
            pageable
        ).map(mapper::toDto);
    }

    public MatrixCaAreaProgDto findByCaIdAreaProg(String caId, String areaCode, String acadProg) {
        MatrixCaAreaProg entity = repository.findByCaIdAreaProg(caId,areaCode,acadProg);
        if (entity == null) {
            throw new ResponseStatusException(HttpStatus.NOT_FOUND, "Matrix CA Area Prog not found");
        }
        return mapper.toDto(entity);
    }

    @Override
    public MatrixCaAreaProgDto save(MatrixCaAreaProgDto dto) {
        MatrixCaAreaProg entity = new MatrixCaAreaProg();
        MatrixCaAreaProgId id = new MatrixCaAreaProgId();

        id.setAcadProg(dto.getAcadProg());
        id.setAreaCode(dto.getAreaCode());
        id.setBeginEffectiveDate(dto.getBeginEffectiveDate());
        id.setEndEffectiveDate(dto.getEndEffectiveDate());
        id.setCaId(dto.getCaId());
        entity.setId(id);

        entity.setInputBy(dto.getInputBy());
        entity.setInputDate(dto.getInputDate());
        entity.setSofiCode(dto.getSofiCode());
        entity.setUpdateBy(dto.getUpdateBy());
        entity.setUpdateDate(dto.getUpdateDate());

        repository.save(entity);
        return mapper.toDto(entity);
    }

    public void delete(MatrixCaAreaProgId id) {
        MatrixCaAreaProgDto dto = findById(id);
        MatrixCaAreaProg entity = mapper.toEntity(dto);
        repository.delete(entity);
    }

    @Override
    public InputStreamResource export(MatrixCaAreaProgFilterRequest filter, Pageable pageable) {
        Page<MatrixCaAreaProgDto> matrixAreas = findFiltered(filter, pageable);

        String dateFormat = "dd-MM-yyyy";

        List<Map<String, Object>> listArea = matrixAreas.getContent().stream().map(matrixArea -> {
            Map<String, Object> formatted = new HashMap<>();
            formatted.put("caId", matrixArea.getCaId());
            formatted.put("areaCode", matrixArea.getAreaCode());
            formatted.put("acadProg", matrixArea.getAcadProg());
            formatted.put("sofiCode", matrixArea.getSofiCode());
            formatted.put("beginEffectiveDate", matrixArea.getBeginEffectiveDate() != null 
                ? matrixArea.getBeginEffectiveDate()
                    .format(DateTimeFormatter.ofPattern(dateFormat)) 
                : null);
            formatted.put("endEffectiveDate", matrixArea.getEndEffectiveDate() != null 
                ? matrixArea.getEndEffectiveDate()
                    .format(DateTimeFormatter.ofPattern(dateFormat)) 
                : null);
            formatted.put("inputBy", matrixArea.getInputBy());
            formatted.put("inputDate", matrixArea.getInputDate() != null 
                ? matrixArea.getInputDate()
                    .format(DateTimeFormatter.ofPattern(dateFormat)) 
                : null);
            formatted.put("updateBy", matrixArea.getUpdateBy());
            formatted.put("updateDate", matrixArea.getUpdateDate() != null 
                ? matrixArea.getUpdateDate()
                    .format(DateTimeFormatter.ofPattern(dateFormat)) 
                : null);
            return formatted;
        }).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("matrixArea", listArea);
        InputStreamResource file = null;
        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(
                            new ClassPathResource("template/MatrixAreaExportTemplate.xlsx")
                                .getInputStream())
                    .build().fill(data, jxlsOutput);
            file = new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
            log.info("Success generating file: {}", file.getFile());
            return file;
        } catch (IOException e) {
            log.info("failed gneerating excel: {}", e.getMessage());
        }

        log.info("file output: {}", file);
        return file;
    }

    public InputStreamResource export(Page<MatrixCaAreaProgDto> matrixAreas) {
        String dateFormat = "dd-MM-yyyy";

        List<Map<String, Object>> listArea = matrixAreas.getContent().stream().map(matrixArea -> {
            Map<String, Object> formatted = new HashMap<>();
            formatted.put("caId", matrixArea.getCaId());
            formatted.put("areaCode", matrixArea.getAreaCode());
            formatted.put("acadProg", matrixArea.getAcadProg());
            formatted.put("sofiCode", matrixArea.getSofiCode());
            formatted.put("beginEffectiveDate", matrixArea.getBeginEffectiveDate() != null 
                ? matrixArea.getBeginEffectiveDate()
                    .format(DateTimeFormatter.ofPattern(dateFormat)) 
                : null);
            formatted.put("endEffectiveDate", matrixArea.getEndEffectiveDate() != null 
                ? matrixArea.getEndEffectiveDate()
                    .format(DateTimeFormatter.ofPattern(dateFormat)) 
                : null);
            formatted.put("inputBy", matrixArea.getInputBy());
            formatted.put("inputDate", matrixArea.getInputDate() != null 
                ? matrixArea.getInputDate()
                    .format(DateTimeFormatter.ofPattern(dateFormat)) 
                : null);
            formatted.put("updateBy", matrixArea.getUpdateBy());
            formatted.put("updateDate", matrixArea.getUpdateDate() != null 
                ? matrixArea.getUpdateDate()
                    .format(DateTimeFormatter.ofPattern(dateFormat)) 
                : null);
            return formatted;
        }).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("matrixArea", listArea);
        InputStreamResource file = null;
        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(
                            new ClassPathResource("template/MatrixAreaExportTemplate.xlsx")
                                .getInputStream())
                    .build().fill(data, jxlsOutput);
            file = new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
            log.info("Success generating file: {}", file.getFile());
            return file;
        } catch (IOException e) {
            log.info("failed gneerating excel: {}", e.getMessage());
        }

        log.info("file output: {}", file);
        return file;
    }

    @Override
    public MatrixCaAreaProgDto findById(MatrixCaAreaProgId id) {
        MatrixCaAreaProg entity = repository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Data not found"));
        return mapper.toDto(entity);
    }

    public Page<MatrixCaAreaProgDto> findAdvanceFilter(
        Specification<MatrixCaAreaProg> spec,
        Pageable pageable
    ) {
       return repository.findAll(spec, pageable).map(mapper::toDto);
    }

}
