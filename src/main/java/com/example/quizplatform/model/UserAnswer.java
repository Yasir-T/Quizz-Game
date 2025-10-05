package com.example.quizplatform.model;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class UserAnswer {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private Long questionId;
    private int selectedOptionIndex;
    
    @ManyToOne
    @JoinColumn(name = "response_id")
    private Response response;
}