package com.jobportal.Job.Portal.Assessment.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "assessments")
public class Assessment {

    @Id
    private String id;

    private String jobId;
    private String candidateId;
    private String status;        // Pending, Completed
    private String result;        // Pass/Fail
    private Integer score;
    private String remarks;

    private String oaTemplateId;  // ✅ link to OA template
}
