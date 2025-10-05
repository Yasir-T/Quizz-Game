package com.example.quizplatform.controller;

import com.example.quizplatform.model.Option;
import com.example.quizplatform.model.Question;
import com.example.quizplatform.model.Quiz;
import com.example.quizplatform.service.QuizService;
import jakarta.servlet.http.HttpSession;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@Controller
@RequestMapping("/quizflow")
public class QuizFlowController {

    @Autowired
    private QuizService quizService;

    @GetMapping("/{quizId}")
    public String startQuiz(@PathVariable Long quizId, HttpSession session) {
        Quiz quiz = quizService.getQuizById(quizId);
        if (quiz == null || quiz.getQuestions().isEmpty()) {
            return "redirect:/quiz/list";
        }
        session.setAttribute("quizId", quizId);
        session.setAttribute("questionIndex", 0);
        session.setAttribute("score", 0);
        return "redirect:/quizflow/question";
    }

    @GetMapping("/question")
    public String showQuestion(HttpSession session, Model model) {
        Long quizId = (Long) session.getAttribute("quizId");
        Integer questionIndex = (Integer) session.getAttribute("questionIndex");
        Integer score = (Integer) session.getAttribute("score");

        if (quizId == null || questionIndex == null || score == null) {
            return "redirect:/quiz/list";
        }

        Quiz quiz = quizService.getQuizById(quizId);
        List<Question> questions = quiz.getQuestions();

        if (questionIndex >= questions.size()) {
            model.addAttribute("score", score);
            model.addAttribute("total", questions.size());
            String message;
            double percentage = (score * 100.0) / questions.size();
            if (percentage >= 80) {
                message = "Excellent!";
            } else if (percentage >= 50) {
                message = "Good job!";
            } else {
                message = "Better luck next time!";
            }
            model.addAttribute("message", message);
            session.invalidate();
            return "quiz-result";
        }

        Question question = questions.get(questionIndex);
        model.addAttribute("question", question);
        model.addAttribute("options", question.getOptions());
        model.addAttribute("questionIndex", questionIndex + 1);
        model.addAttribute("totalQuestions", questions.size());
        return "take-quiz";
    }

    @PostMapping("/answer")
    public String submitAnswer(@RequestParam int selectedOptionIndex, HttpSession session, Model model) {
        Long quizId = (Long) session.getAttribute("quizId");
        Integer questionIndex = (Integer) session.getAttribute("questionIndex");
        Integer score = (Integer) session.getAttribute("score");

        if (quizId == null || questionIndex == null || score == null) {
            return "redirect:/quiz/list";
        }

        Quiz quiz = quizService.getQuizById(quizId);
        List<Question> questions = quiz.getQuestions();

        if (questionIndex >= questions.size()) {
            return "redirect:/quizflow/question";
        }

        Question question = questions.get(questionIndex);
        boolean isCorrect = (selectedOptionIndex == question.getCorrectOptionIndex());

        if (isCorrect) {
            score++;
            session.setAttribute("score", score);
        }

        model.addAttribute("isCorrect", isCorrect);
        model.addAttribute("correctOptionIndex", question.getCorrectOptionIndex());
        model.addAttribute("questionIndex", questionIndex + 1);
        model.addAttribute("totalQuestions", questions.size());

        // Prepare for next question
        session.setAttribute("questionIndex", questionIndex + 1);

        return "answer-feedback";
    }
}
