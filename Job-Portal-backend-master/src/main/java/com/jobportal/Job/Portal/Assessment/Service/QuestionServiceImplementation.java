package com.jobportal.Job.Portal.Assessment.Service;

import com.jobportal.Job.Portal.Assessment.DTO.QuestionDTO;
import com.jobportal.Job.Portal.Assessment.Entity.Question;
import com.jobportal.Job.Portal.Assessment.Repository.QuestionRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class QuestionServiceImplementation implements QuestionService {

    @Autowired
    private QuestionRepository questionRepository;

    @Override
    public Question createQuestion(QuestionDTO dto) {
        Question question = new Question();
        question.setType(dto.getType());
        question.setQuestion(dto.getQuestion());
        question.setOptions(dto.getOptions());   // ✅ works because both are List<String>
        question.setAnswer(dto.getAnswer());
        question.setDifficulty(dto.getDifficulty());
        return questionRepository.save(question);
    }

    @Override
    public List<Question> getAllQuestions() {
        return questionRepository.findAll();
    }

    @Override
    public List<Question> getQuestionsByType(String type) {
        return questionRepository.findByType(type);
    }

    @Override
    public List<Question> getQuestionsByDifficulty(String difficulty) {
        return questionRepository.findByDifficulty(difficulty);
    }

    @Override
    public List<Question> getQuestionsByTypeAndDifficulty(String type, String difficulty) {
        return questionRepository.findByTypeAndDifficulty(type, difficulty);
    }
}
