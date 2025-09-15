package com.jobportal.Job.Portal.Assessment.Service;

import com.jobportal.Job.Portal.Assessment.DTO.OATemplateDTO;
import com.jobportal.Job.Portal.Assessment.Entity.OATemplate;
import com.jobportal.Job.Portal.Assessment.Repository.OATemplateRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class OATemplateServiceImplementation implements OATemplateService {

    @Autowired
    private OATemplateRepository repository;

    @Override
    public OATemplate createTemplate(OATemplateDTO dto) {
        OATemplate template = new OATemplate();
        template.setName(dto.getName());
        template.setDescription(dto.getDescription());
        template.setQuestionIds(dto.getQuestionIds());
        template.setCodingQuestionIds(dto.getCodingQuestionIds());
        return repository.save(template);
    }

    @Override
    public List<OATemplate> getAllTemplates() {
        return repository.findAll();
    }

    @Override
    public OATemplate getTemplateById(String id) {
        return repository.findById(id).orElse(null);
    }
}
