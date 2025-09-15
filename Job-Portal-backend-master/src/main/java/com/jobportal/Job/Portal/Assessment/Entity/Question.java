package com.jobportal.Job.Portal.Assessment.Entity;

import lombok.Data;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.util.List;

@Data
@Document(collection = "questions")
public class Question {

    @Id
    private String id;

    private String type;
    private String question;
    private List<String> options;   // ✅ matches DTO
    private String answer;
    private String difficulty;
}
