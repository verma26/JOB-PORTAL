package com.jobportal.Job.Portal.Assessment.Service;

import com.jobportal.Job.Portal.Assessment.DTO.AssessmentDTO;
import com.jobportal.Job.Portal.Assessment.Entity.Assessment;
import java.util.List;

public interface AssessmentService {

    Assessment assignAssessment(AssessmentDTO assessmentDTO);

    List<Assessment> getAssessmentsForCandidate(String candidateId);

    List<Assessment> getAssessmentsForJob(String jobId);

    Assessment updateAssessmentResult(String assessmentId, AssessmentDTO updatedAssessment);
}
