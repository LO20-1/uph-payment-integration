package valid.uph.webapp.service.setupimpl;

import java.io.ByteArrayInputStream;
import java.io.IOException;
import java.time.format.DateTimeFormatter;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jxls.transform.poi.JxlsPoiTemplateFillerBuilder;
import org.springframework.core.env.Environment;
import org.springframework.core.io.ClassPathResource;
import org.springframework.core.io.InputStreamResource;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import valid.uph.webapp.mapper.BeasiswaBlockMapper;
import valid.uph.webapp.model.BeasiswaBlock;
import valid.uph.webapp.model.dto.BeasiswaBlockDto;
import valid.uph.webapp.model.request.BeasiswaBlockFilterRequest;
import valid.uph.webapp.repository.BeasiswaBlockRepository;
import valid.uph.webapp.service.SetupService;
import valid.uph.webapp.util.JxlsOutputStream;

@Slf4j
@Service
@RequiredArgsConstructor
public class BeasiswaBlockService implements SetupService<BeasiswaBlockDto, BeasiswaBlockFilterRequest, String> {

    private final BeasiswaBlockRepository repository;
    private final BeasiswaBlockMapper mapper;

    @Override
    public Page<BeasiswaBlockDto> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDto);
    }

    
    public Page<BeasiswaBlockDto> findAdvanceFilter(
        Specification<BeasiswaBlock> spec,
        Pageable pageable
    ) {
       return repository.findAll(spec, pageable).map(mapper::toDto);
    }

    @Override
    public Page<BeasiswaBlockDto> findFiltered(BeasiswaBlockFilterRequest filter, Pageable pageable) {
        if(filter.getStudentId() == null) {
            filter.setStudentId("");
        }
        filter.setStudentId("%"+filter.getStudentId()+"%");
        return repository.findByFilter(filter, pageable).map(mapper::toDto);
    }

    @Override
    public BeasiswaBlockDto findById(String id) {
        return repository.findById(id)
                .map(mapper::toDto)
                .orElseThrow(() -> new RuntimeException("Beasiswa Block not found"));
    }

    @Override
    public BeasiswaBlockDto save(BeasiswaBlockDto dto) {
        return mapper.toDto(repository.save(mapper.toEntity(dto)));
    }

    @Override
    public void delete(String id) {
        repository.deleteById(id);
    }

    @Override
    public InputStreamResource export(BeasiswaBlockFilterRequest filter, Pageable pageable) {

        Page<BeasiswaBlockDto> blockEpayments = findFiltered(filter, pageable);
        String dateFormat = "dd-MM-yyyy";

        List<Map<String, Object>> listArea = blockEpayments
            .getContent().stream().map(blockEpayment -> {
                Map<String, Object> formatted = new HashMap<>();
                formatted.put("studentId", blockEpayment.getStudentId());
                formatted.put("blockStartDate", blockEpayment.getBlockStartDate() != null 
                    ? blockEpayment.getBlockStartDate()
                        .format(DateTimeFormatter.ofPattern(dateFormat)) 
                    : null);
                formatted.put("blockEndDate", blockEpayment.getBlockEndDate() != null 
                    ? blockEpayment.getBlockEndDate()
                        .format(DateTimeFormatter.ofPattern(dateFormat)) 
                    : null);
                return formatted;
            }
        ).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("blockEpayment", listArea);
        InputStreamResource file = null;
        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(
                            new ClassPathResource("template/BlockEpaymentExportTemplate.xlsx")
                                .getInputStream())
                    .build().fill(data, jxlsOutput);
            file = new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
            return file;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file;
    }

    public InputStreamResource export(Page<BeasiswaBlockDto> blockEpayments) {
        String dateFormat = "dd-MM-yyyy";

        List<Map<String, Object>> listArea = blockEpayments
            .getContent().stream().map(blockEpayment -> {
                Map<String, Object> formatted = new HashMap<>();
                formatted.put("studentId", blockEpayment.getStudentId());
                formatted.put("blockStartDate", blockEpayment.getBlockStartDate() != null 
                    ? blockEpayment.getBlockStartDate()
                        .format(DateTimeFormatter.ofPattern(dateFormat)) 
                    : null);
                formatted.put("blockEndDate", blockEpayment.getBlockEndDate() != null 
                    ? blockEpayment.getBlockEndDate()
                        .format(DateTimeFormatter.ofPattern(dateFormat)) 
                    : null);
                return formatted;
            }
        ).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("blockEpayment", listArea);
        InputStreamResource file = null;
        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(
                            new ClassPathResource("template/BlockEpaymentExportTemplate.xlsx")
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

