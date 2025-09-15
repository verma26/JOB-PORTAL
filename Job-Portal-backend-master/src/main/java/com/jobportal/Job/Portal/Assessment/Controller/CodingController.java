package com.jobportal.Job.Portal.Assessment.Controller;

import com.jobportal.Job.Portal.Assessment.DTO.CodingSubmissionDTO;
import com.jobportal.Job.Portal.Assessment.Entity.CodingSubmission;
import com.jobportal.Job.Portal.Assessment.Service.CodingService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;
import java.util.List;

@RestController
@RequestMapping("/api/coding")
public class CodingController {

    @Autowired
    private CodingService codingService;

    // Candidate: Submit code
    @PostMapping("/submit")
    public CodingSubmission submitCode(@Valid @RequestBody CodingSubmissionDTO submissionDTO) {
        return codingService.submitCode(submissionDTO);
    }

    // Candidate: View their submissions
    @GetMapping("/candidate/{candidateId}")
    public List<CodingSubmission> getByCandidate(@PathVariable String candidateId) {
        return codingService.getSubmissionsForCandidate(candidateId);
    }

    // HR: View submissions for a question
    @GetMapping("/question/{questionId}")
    public List<CodingSubmission> getByQuestion(@PathVariable String questionId) {
        return codingService.getSubmissionsForQuestion(questionId);
    }
}
