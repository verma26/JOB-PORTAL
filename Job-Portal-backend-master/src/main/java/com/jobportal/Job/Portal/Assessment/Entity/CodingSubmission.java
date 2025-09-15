package com.jobportal.Job.Portal.Assessment.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Document(collection = "codingsubmissions")
public class CodingSubmission {

    @Id
    private String id;

    private String candidateId;
    private String questionId;
    private String code;
    private String language;
    private String status;           // "Passed", "Failed", "Pending"
    private String output;

    private Integer testCasesPassed;
    private Integer totalTestCases;

    private LocalDateTime submissionTime;
    private Long executionTimeMs;
}
