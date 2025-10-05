package com.example.quizplatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.quizplatform.model.Option;

public interface OptionRepository extends JpaRepository<Option, Long> {}