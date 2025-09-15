package com.jobportal.Job.Portal.Assessment.DTO;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class CodingSubmissionDTO {

    private String id;

    @NotBlank(message = "Candidate ID is required")
    private String candidateId;

    @NotBlank(message = "Question ID is required")
    private String questionId;

    @NotBlank(message = "Code cannot be empty")
    private String code;

    private String language;
    private String status;
    private String output;

    private Integer testCasesPassed;
    private Integer totalTestCases;
}
