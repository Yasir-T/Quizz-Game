package com.example.quizplatform.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "quiz_option") // <-- avoid reserved keyword
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Option {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String text;
    
    @ManyToOne
    @JoinColumn(name = "question_id")
    private Question question;
}
