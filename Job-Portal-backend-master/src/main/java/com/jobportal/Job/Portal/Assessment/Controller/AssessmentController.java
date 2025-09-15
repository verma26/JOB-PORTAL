package com.jobportal.Job.Portal.Assessment.Controller;

import com.jobportal.Job.Portal.Assessment.DTO.AssessmentDTO;
import com.jobportal.Job.Portal.Assessment.Entity.Assessment;
import com.jobportal.Job.Portal.Assessment.Service.AssessmentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/assessments")
public class AssessmentController {

    @Autowired
    private AssessmentService service;

    // HR assigns assessment
    @PostMapping("/assign")
    public Assessment assignAssessment(@Valid @RequestBody AssessmentDTO dto) {
        return service.assignAssessment(dto);
    }

    // Candidate fetches their assessments
    @GetMapping("/candidate/{candidateId}")
    public List<Assessment> getByCandidate(@PathVariable String candidateId) {
        return service.getAssessmentsForCandidate(candidateId);
    }

    // HR fetches all assessments for a job
    @GetMapping("/job/{jobId}")
    public List<Assessment> getByJob(@PathVariable String jobId) {
        return service.getAssessmentsForJob(jobId);
    }

    // HR updates result (score, remarks, status, pass/fail)
    @PutMapping("/{id}")
    public Assessment updateResult(@PathVariable String id, @RequestBody AssessmentDTO dto) {
        return service.updateAssessmentResult(id, dto);
    }
}
