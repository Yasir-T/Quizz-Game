package com.example.quizplatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.quizplatform.model.Question;

public interface QuestionRepository extends JpaRepository<Question, Long> {}