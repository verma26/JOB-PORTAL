package com.jobportal.Job.Portal.Assessment.DTO;

import lombok.Data;
import jakarta.validation.constraints.NotBlank;
import java.util.List;

@Data
public class QuestionDTO {

    private String id;

    @NotBlank(message = "Type is required")
    private String type;

    @NotBlank(message = "Question text is required")
    private String question;

    private List<String> options;   // ✅ fixed: List<String>, not String[]

    private String answer;
    private String difficulty;
}
