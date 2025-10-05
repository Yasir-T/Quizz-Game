package com.example.quizplatform.service;

import com.example.quizplatform.model.Response;
import com.example.quizplatform.repository.ResponseRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ScoreService {
    @Autowired
    private ResponseRepository responseRepository;
    
    public void saveResponse(Response response) {
        responseRepository.save(response);
    }
    
    public List<Response> getLeaderboard() {
        return responseRepository.findTop10ByOrderByScoreDesc();
    }
}