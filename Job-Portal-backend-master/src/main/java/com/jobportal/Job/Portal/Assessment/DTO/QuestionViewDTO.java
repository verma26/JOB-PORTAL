package com.jobportal.Job.Portal.Assessment.DTO;

import java.io.Serializable;
import java.util.List;

public class QuestionViewDTO implements Serializable {

    private String id;
    private String type;
    private String question;
    private List<String> options;
    private String difficulty;

    public QuestionViewDTO() {}

    public String getId() { return id; }
    public void setId(String id) { this.id = id; }

    public String getType() { return type; }
    public void setType(String type) { this.type = type; }

    public String getQuestion() { return question; }
    public void setQuestion(String question) { this.question = question; }

    public List<String> getOptions() { return options; }
    public void setOptions(List<String> options) { this.options = options; }

    public String getDifficulty() { return difficulty; }
    public void setDifficulty(String difficulty) { this.difficulty = difficulty; }
}
