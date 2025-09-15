package com.jobportal.Job.Portal.Assessment.Service;

import com.jobportal.Job.Portal.Assessment.DTO.QuestionDTO;
import com.jobportal.Job.Portal.Assessment.Entity.Question;
import java.util.List;

public interface QuestionService {

    Question createQuestion(QuestionDTO questionDTO);

    List<Question> getAllQuestions();

    List<Question> getQuestionsByType(String type);

    List<Question> getQuestionsByDifficulty(String difficulty);

    List<Question> getQuestionsByTypeAndDifficulty(String type, String difficulty);
}
