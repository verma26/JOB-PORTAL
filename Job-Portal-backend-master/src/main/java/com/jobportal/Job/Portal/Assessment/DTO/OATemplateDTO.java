package com.jobportal.Job.Portal.Assessment.DTO;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Data
public class OATemplateDTO {
    private String id;

    @NotBlank(message = "Name is required")
    private String name;

    private String description;
    private List<String> questionIds;
    private List<String> codingQuestionIds;
}
