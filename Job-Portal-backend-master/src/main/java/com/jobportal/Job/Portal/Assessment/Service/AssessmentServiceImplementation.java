package com.jobportal.Job.Portal.Assessment.Service;

import com.jobportal.Job.Portal.Assessment.DTO.AssessmentDTO;
import com.jobportal.Job.Portal.Assessment.Entity.Assessment;
import com.jobportal.Job.Portal.Assessment.Repository.AssessmentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AssessmentServiceImplementation implements AssessmentService {

    @Autowired
    private AssessmentRepository assessmentRepository;

    @Override
    public Assessment assignAssessment(AssessmentDTO assessmentDTO) {
        Assessment assessment = new Assessment();
        assessment.setJobId(assessmentDTO.getJobId());
        assessment.setCandidateId(assessmentDTO.getCandidateId());
        assessment.setStatus("pending"); // default when assigned
        assessment.setScore(assessmentDTO.getScore());
        assessment.setResult(assessmentDTO.getResult());
        return assessmentRepository.save(assessment);
    }

    @Override
    public List<Assessment> getAssessmentsForCandidate(String candidateId) {
        return assessmentRepository.findByCandidateId(candidateId);
    }

    @Override
    public List<Assessment> getAssessmentsForJob(String jobId) {
        return assessmentRepository.findByJobId(jobId);
    }

    @Override
    public Assessment updateAssessmentResult(String assessmentId, AssessmentDTO updatedAssessment) {
        return assessmentRepository.findById(assessmentId).map(existing -> {
            existing.setStatus(updatedAssessment.getStatus());
            existing.setScore(updatedAssessment.getScore());
            existing.setResult(updatedAssessment.getResult());
            return assessmentRepository.save(existing);
        }).orElse(null);
    }
}
