package valid.uph.opcs.controller;

import lombok.RequiredArgsConstructor;
import valid.uph.opcs.service.impl.AcadProgService;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequiredArgsConstructor
@RequestMapping("/opcs/sysadm/acad-prog")
public class AcadProgController {

    private final AcadProgService service;

    @GetMapping("/descr")
    public String getAcadProgDescr(
        @RequestParam String acadProg,
        @RequestParam String institution
    ) {
        return service.getLatestDescr(acadProg, institution);
    }
}

