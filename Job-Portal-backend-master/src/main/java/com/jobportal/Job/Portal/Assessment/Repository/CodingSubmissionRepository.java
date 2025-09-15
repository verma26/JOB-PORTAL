package com.jobportal.Job.Portal.Assessment.Repository;

import com.jobportal.Job.Portal.Assessment.Entity.CodingSubmission;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface CodingSubmissionRepository extends MongoRepository<CodingSubmission, String> {
    List<CodingSubmission> findByCandidateId(String candidateId);
    List<CodingSubmission> findByQuestionId(String questionId);
}
