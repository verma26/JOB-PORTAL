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
    private AssessmentService assessmentService;

    // HR: Assign assessment
    @PostMapping
    public Assessment assignAssessment(@Valid @RequestBody AssessmentDTO assessmentDTO) {
        return assessmentService.assignAssessment(assessmentDTO);
    }

    // Candidate: View their assessments
    @GetMapping("/candidate/{candidateId}")
    public List<Assessment> getForCandidate(@PathVariable String candidateId) {
        return assessmentService.getAssessmentsForCandidate(candidateId);
    }

    // HR: View all assessments for a job
    @GetMapping("/job/{jobId}")
    public List<Assessment> getForJob(@PathVariable String jobId) {
        return assessmentService.getAssessmentsForJob(jobId);
    }

    // HR: Update assessment result
    @PutMapping("/{assessmentId}")
    public Assessment updateResult(@PathVariable String assessmentId,
                                   @Valid @RequestBody AssessmentDTO updatedAssessment) {
        return assessmentService.updateAssessmentResult(assessmentId, updatedAssessment);
    }
}
