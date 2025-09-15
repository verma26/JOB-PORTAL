package com.jobportal.Job.Portal.Assessment.Repository;

import com.jobportal.Job.Portal.Assessment.Entity.OATemplate;
import org.springframework.data.mongodb.repository.MongoRepository;

public interface OATemplateRepository extends MongoRepository<OATemplate, String> {
}
