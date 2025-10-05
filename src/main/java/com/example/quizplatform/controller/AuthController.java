package com.example.quizplatform.controller;

import com.example.quizplatform.model.User;
import com.example.quizplatform.service.AuthService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class AuthController {
    @Autowired
    private AuthService authService;
    
    @GetMapping("/register")
    public String showRegisterPage() {
        return "register";
    }
    
    @PostMapping("/register")
    public String registerUser(
            @RequestParam String username,
            @RequestParam String password,
            @RequestParam String email,
            Model model) {
        User user = new User();
        user.setUsername(username);
        user.setPassword(password);
        user.setEmail(email);
        
        if (authService.registerUser(user)) {
            return "redirect:/login";
        } else {
            model.addAttribute("error", "Username already exists");
            return "register";
        }
    }
    
    @GetMapping("/login")
    public String showLoginPage() {
        return "login";
    }
}