package com.jobportal.Job.Portal.Assessment.Controller;

import com.jobportal.Job.Portal.Assessment.DTO.QuestionDTO;
import com.jobportal.Job.Portal.Assessment.Entity.Question;
import com.jobportal.Job.Portal.Assessment.Service.QuestionService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import jakarta.validation.Valid;   // ✅ Correct import
import java.util.List;

@RestController
@RequestMapping("/api/questions")
public class QuestionController {

    @Autowired
    private QuestionService questionService;

    // HR: Add new question
    @PostMapping
    public Question addQuestion(@Valid @RequestBody QuestionDTO questionDTO) {
        return questionService.createQuestion(questionDTO);
    }

    // HR & Candidate: Get all questions
    @GetMapping
    public List<Question> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    // HR & Candidate: Get questions by type
    @GetMapping("/type/{type}")
    public List<Question> getByType(@PathVariable String type) {
        return questionService.getQuestionsByType(type);
    }

    // HR & Candidate: Get questions by difficulty
    @GetMapping("/difficulty/{difficulty}")
    public List<Question> getByDifficulty(@PathVariable String difficulty) {
        return questionService.getQuestionsByDifficulty(difficulty);
    }

    // HR & Candidate: Get questions by type and difficulty
    @GetMapping("/{type}/{difficulty}")
    public List<Question> getByTypeAndDifficulty(@PathVariable String type,
                                                 @PathVariable String difficulty) {
        return questionService.getQuestionsByTypeAndDifficulty(type, difficulty);
    }
}
