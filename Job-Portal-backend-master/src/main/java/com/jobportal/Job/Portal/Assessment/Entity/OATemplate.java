package com.jobportal.Job.Portal.Assessment.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Data
@Document(collection = "oa_templates")
public class OATemplate {
    @Id
    private String id;
    private String name;
    private String description;
    private List<String> questionIds;        // MCQ references
    private List<String> codingQuestionIds;  // Coding references
}
