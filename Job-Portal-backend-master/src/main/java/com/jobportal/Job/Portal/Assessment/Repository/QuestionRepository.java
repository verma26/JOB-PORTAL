package com.jobportal.Job.Portal.Assessment.Repository;

import com.jobportal.Job.Portal.Assessment.Entity.Question;
import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends MongoRepository<Question, String> {

    // Custom queries
    List<Question> findByType(String type);  // e.g., aptitude, core, coding
    List<Question> findByDifficulty(String difficulty);  // e.g., easy, medium, hard
    List<Question> findByTypeAndDifficulty(String type, String difficulty);
}
