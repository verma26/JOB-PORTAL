package com.jobportal.Job.Portal.Assessment.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;

@Data
@Document(collection = "assessments")
public class Assessment {

    @Id
    private String id;

    private String jobId;        // HR assigns
    private String candidateId;  // Candidate linked
    private String status;
    private String result;   // ✅ added this
// "Pending", "Completed"

    // Optional but useful
    private Integer score;
    private String remarks;
}
