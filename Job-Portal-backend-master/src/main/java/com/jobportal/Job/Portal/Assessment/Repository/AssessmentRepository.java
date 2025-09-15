package com.jobportal.Job.Portal.Assessment.Repository;

import com.jobportal.Job.Portal.Assessment.Entity.Assessment;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface AssessmentRepository extends MongoRepository<Assessment, String> {

    List<Assessment> findByCandidateId(String candidateId);
    List<Assessment> findByJobId(String jobId);
    Assessment findByCandidateIdAndJobId(String candidateId, String jobId);
}
