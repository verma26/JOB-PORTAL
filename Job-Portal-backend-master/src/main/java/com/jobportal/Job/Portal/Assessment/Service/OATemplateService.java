package com.jobportal.Job.Portal.Assessment.Service;

import com.jobportal.Job.Portal.Assessment.DTO.OATemplateDTO;
import com.jobportal.Job.Portal.Assessment.Entity.OATemplate;
import java.util.List;

public interface OATemplateService {
    OATemplate createTemplate(OATemplateDTO dto);
    List<OATemplate> getAllTemplates();
    OATemplate getTemplateById(String id);
}
