package com.jobportal.Job.Portal.Assessment.Service;

import com.jobportal.Job.Portal.Assessment.DTO.CodingSubmissionDTO;
import com.jobportal.Job.Portal.Assessment.Entity.CodingSubmission;
import java.util.List;

public interface CodingService {

    CodingSubmission submitCode(CodingSubmissionDTO submissionDTO);

    List<CodingSubmission> getSubmissionsForCandidate(String candidateId);

    List<CodingSubmission> getSubmissionsForQuestion(String questionId);
}
