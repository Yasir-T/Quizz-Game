package com.example.quizplatform.repository;

import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;

import com.example.quizplatform.model.Quiz;

public interface QuizRepository extends JpaRepository<Quiz, Long> {
    List<Quiz> findByCreatorId(Long creatorId);
}