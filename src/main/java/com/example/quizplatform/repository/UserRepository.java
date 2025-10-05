package com.example.quizplatform.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.quizplatform.model.User;

public interface UserRepository extends JpaRepository<User, Long> {
    User findByUsername(String username);
}