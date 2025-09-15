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
    private AssessmentRepository repository;

    @Override
    public Assessment assignAssessment(AssessmentDTO dto) {
        Assessment assessment = new Assessment();
        assessment.setJobId(dto.getJobId());
        assessment.setCandidateId(dto.getCandidateId());
        assessment.setStatus("Pending"); // default
        assessment.setOaTemplateId(dto.getOaTemplateId()); // ✅ new link
        assessment.setScore(dto.getScore());
        assessment.setRemarks(dto.getRemarks());
        assessment.setResult(dto.getResult());

        return repository.save(assessment);
    }

    @Override
    public List<Assessment> getAssessmentsForCandidate(String candidateId) {
        return repository.findByCandidateId(candidateId);
    }

    @Override
    public List<Assessment> getAssessmentsForJob(String jobId) {
        return repository.findByJobId(jobId);
    }

    @Override
    public Assessment updateAssessmentResult(String id, AssessmentDTO dto) {
        Assessment assessment = repository.findById(id).orElse(null);
        if (assessment != null) {
            if (dto.getStatus() != null) assessment.setStatus(dto.getStatus());
            if (dto.getScore() != null) assessment.setScore(dto.getScore());
            if (dto.getRemarks() != null) assessment.setRemarks(dto.getRemarks());
            if (dto.getResult() != null) assessment.setResult(dto.getResult());
            repository.save(assessment);
        }
        return assessment;
    }
}
