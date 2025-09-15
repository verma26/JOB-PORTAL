package com.jobportal.Job.Portal.Assessment.DTO;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;

@Data
public class AssessmentDTO {
    private String id;

    @NotBlank(message = "Job ID is required")
    private String jobId;

    @NotBlank(message = "Candidate ID is required")
    private String candidateId;

    private String status;
    private Integer score;
    private String remarks;
    private String result;

    private String oaTemplateId;  // ✅ HR selects template
}
