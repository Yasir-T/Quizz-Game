package com.example.quizplatform.controller;

import com.example.quizplatform.model.Quiz;
import com.example.quizplatform.service.QuizService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

@Controller
public class QuizController {
    @Autowired
    private QuizService quizService;
    
    @GetMapping("/quiz/list")
    public String showQuizList(Model model) {
        model.addAttribute("quizzes", quizService.getAllQuizzes());
        return "quiz-list";
    }
    
    @GetMapping("/quiz/{id}")
    public String showQuiz(@PathVariable Long id, Model model) {
        Quiz quiz = quizService.getQuizById(id);
        if (quiz == null) {
            return "error";
        }
        // Initialize quiz taking with first question
        if (quiz.getQuestions() == null || quiz.getQuestions().isEmpty()) {
            return "error";
        }
        int questionIndex = 1;
        var question = quiz.getQuestions().get(0);
        var options = question.getOptions();

        model.addAttribute("quiz", quiz);
        model.addAttribute("questionIndex", questionIndex);
        model.addAttribute("totalQuestions", quiz.getQuestions().size());
        model.addAttribute("question", question);
        model.addAttribute("options", options);

        return "take-quiz";
    }

    @GetMapping("/quiz/start")
    public String startQuiz() {
        var quizzes = quizService.getAllQuizzes();
        if (quizzes.isEmpty()) {
            return "redirect:/quiz/list";
        }
        Long firstQuizId = quizzes.get(0).getId();
        return "redirect:/quiz/" + firstQuizId;
    }
}
