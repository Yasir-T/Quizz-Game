package com.example.quizplatform.controller;

import com.example.quizplatform.model.Response;
import com.example.quizplatform.service.ScoreService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class ScoreController {
    @Autowired
    private ScoreService scoreService;
    
    @GetMapping("/leaderboard")
    public String showLeaderboard(Model model) {
        model.addAttribute("scores", scoreService.getLeaderboard());
        return "leaderboard";
    }
}