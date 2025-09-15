package com.jobportal.Job.Portal.Assessment.Repository;

import com.jobportal.Job.Portal.Assessment.Entity.Assessment;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface AssessmentRepository extends MongoRepository<Assessment, String> {
    List<Assessment> findByCandidateId(String candidateId);
    List<Assessment> findByJobId(String jobId);
}
