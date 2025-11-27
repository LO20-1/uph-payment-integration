package valid.uph.webapp.service.setupimpl;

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
import lombok.RequiredArgsConstructor;
import valid.uph.webapp.mapper.OpcsQuotaMapper;
import valid.uph.webapp.model.OpcsQuota;
import valid.uph.webapp.model.dto.OpcsQuotaDto;
import valid.uph.webapp.model.key.OpcsQuotaId;
import valid.uph.webapp.model.request.OpcsQuotaFilterRequest;
import valid.uph.webapp.repository.OpcsQuotaRepository;
import valid.uph.webapp.service.SetupService;
import valid.uph.webapp.util.JxlsOutputStream;

@Service
@RequiredArgsConstructor
public class OpcsQuotaService implements SetupService<OpcsQuotaDto, OpcsQuotaFilterRequest, OpcsQuotaId> {
    private final OpcsQuotaRepository repository;
    private final OpcsQuotaMapper mapper;

    @Override
    public Page<OpcsQuotaDto> findAll(Pageable pageable) {
        return repository.findAll(pageable).map(mapper::toDto);
    }

    public Page<OpcsQuotaDto> findAdvanceFilter(
        Specification<OpcsQuota> spec,
        Pageable pageable
    ) {
       return repository.findAll(spec, pageable).map(mapper::toDto);
    }

    @Override
    public Page<OpcsQuotaDto> findFiltered(OpcsQuotaFilterRequest filterRequest, Pageable pageable) {
        return repository.findFiltered(filterRequest, pageable).map(mapper::toDto);
    }

    @Override
    public OpcsQuotaDto findById(OpcsQuotaId id) {
        return repository.findById(id)
            .map(mapper::toDto)
            .orElseThrow(() -> new RuntimeException("Not found"));
    }

    @Override
    public OpcsQuotaDto save(OpcsQuotaDto dto) {
        OpcsQuota entity = new OpcsQuota();
        OpcsQuotaId id = new OpcsQuotaId();
    
        id.setAreaCode(dto.getAreaCode());
        id.setAcadProg(dto.getAcadProg());
        id.setStrm(dto.getStrm());
    
        entity.setId(id);
        entity.setKuotaAsOff(dto.getKuotaAsOff());
        entity.setKuotaAwal(dto.getKuotaAwal());
        entity.setKuotaCur(dto.getKuotaCur());
        
        repository.save(entity);
        return mapper.toDto(entity);
    }

    @Override
    public void delete(OpcsQuotaId id) {
        repository.deleteById(id);
    }

    @Override
    public InputStreamResource export(OpcsQuotaFilterRequest filterRequest, Pageable pageable) {

        Page<OpcsQuotaDto> quotaPmbs = findFiltered(filterRequest, pageable);
        String dateFormat = "dd-MM-yyyy";

        List<Map<String, Object>> listArea = quotaPmbs.getContent().stream().map(quotaPmb -> {
            Map<String, Object> formatted = new HashMap<>();
            formatted.put("area", quotaPmb.getAreaCode());
            formatted.put("strm", quotaPmb.getStrm());
            formatted.put("acadProg", quotaPmb.getAcadProg());
            formatted.put("beginQuota", quotaPmb.getKuotaAwal());
            formatted.put("currentQuota", quotaPmb.getKuotaCur());
            formatted.put("lastStatusDate", quotaPmb.getKuotaAsOff() != null 
                ? quotaPmb.getKuotaAsOff().format(DateTimeFormatter.ofPattern(dateFormat)) 
                : null);
            return formatted;
        }).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("quotaPmb", listArea);
        InputStreamResource file = null;
        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(
                            new ClassPathResource("template/QuotaPMBExportTemplate.xlsx")
                                .getInputStream())
                    .build().fill(data, jxlsOutput);
            file = new InputStreamResource(new ByteArrayInputStream(jxlsOutput.getByteArray()));
            return file;
        } catch (IOException e) {
            e.printStackTrace();
        }
        return file;
    }

    public InputStreamResource export(Page<OpcsQuotaDto> quotaPmbs) {
        String dateFormat = "dd-MM-yyyy";

        List<Map<String, Object>> listArea = quotaPmbs.getContent().stream().map(quotaPmb -> {
            Map<String, Object> formatted = new HashMap<>();
            formatted.put("area", quotaPmb.getAreaCode());
            formatted.put("strm", quotaPmb.getStrm());
            formatted.put("acadProg", quotaPmb.getAcadProg());
            formatted.put("beginQuota", quotaPmb.getKuotaAwal());
            formatted.put("currentQuota", quotaPmb.getKuotaCur());
            formatted.put("lastStatusDate", quotaPmb.getKuotaAsOff() != null 
                ? quotaPmb.getKuotaAsOff().format(DateTimeFormatter.ofPattern(dateFormat)) 
                : null);
            return formatted;
        }).toList();
        Map<String, Object> data = new HashMap<>();
        data.put("quotaPmb", listArea);
        InputStreamResource file = null;
        try {
            JxlsOutputStream jxlsOutput = new JxlsOutputStream();
            JxlsPoiTemplateFillerBuilder.newInstance()
                    .withTemplate(
                            new ClassPathResource("template/QuotaPMBExportTemplate.xlsx")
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
