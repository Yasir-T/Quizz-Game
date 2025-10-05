package com.example.quizplatform.model;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Response {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long userId;
    private Long quizId;
    private int score;
    private Date takenAt;
    
    @OneToMany(mappedBy = "response", cascade = CascadeType.ALL)
    private List<UserAnswer> answers = new ArrayList<>();
}