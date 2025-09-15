package com.jobportal.Job.Portal.Assessment.Controller;

import com.jobportal.Job.Portal.Assessment.DTO.OATemplateDTO;
import com.jobportal.Job.Portal.Assessment.Entity.OATemplate;
import com.jobportal.Job.Portal.Assessment.Service.OATemplateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/oa")
public class OATemplateController {

    @Autowired
    private OATemplateService service;

    @PostMapping("/create")
    public OATemplate createTemplate(@Valid @RequestBody OATemplateDTO dto) {
        return service.createTemplate(dto);
    }

    @GetMapping
    public List<OATemplate> getAllTemplates() {
        return service.getAllTemplates();
    }

    @GetMapping("/{id}")
    public OATemplate getTemplateById(@PathVariable String id) {
        return service.getTemplateById(id);
    }
}
