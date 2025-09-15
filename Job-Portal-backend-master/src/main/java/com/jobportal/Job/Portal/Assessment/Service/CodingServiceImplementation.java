package com.jobportal.Job.Portal.Assessment.Service;

import com.jobportal.Job.Portal.Assessment.DTO.CodingSubmissionDTO;
import com.jobportal.Job.Portal.Assessment.Entity.CodingSubmission;
import com.jobportal.Job.Portal.Assessment.Repository.CodingSubmissionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CodingServiceImplementation implements CodingService {

    @Autowired
    private CodingSubmissionRepository codingSubmissionRepository;

    @Override
    public CodingSubmission submitCode(CodingSubmissionDTO submissionDTO) {
        CodingSubmission submission = new CodingSubmission();
        submission.setCandidateId(submissionDTO.getCandidateId());
        submission.setQuestionId(submissionDTO.getQuestionId());
        submission.setCode(submissionDTO.getCode());
        submission.setLanguage(submissionDTO.getLanguage());

        // TODO: integrate with Judge0 or custom evaluator later
        submission.setStatus("pending");
        submission.setTestCasesPassed(0);
        submission.setTotalTestCases(0);

        return codingSubmissionRepository.save(submission);
    }

    @Override
    public List<CodingSubmission> getSubmissionsForCandidate(String candidateId) {
        return codingSubmissionRepository.findByCandidateId(candidateId);
    }

    @Override
    public List<CodingSubmission> getSubmissionsForQuestion(String questionId) {
        return codingSubmissionRepository.findByQuestionId(questionId);
    }
}
