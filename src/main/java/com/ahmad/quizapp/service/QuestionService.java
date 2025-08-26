package com.ahmad.quizapp.service;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.ahmad.quizapp.dao.QuestionRepo;
import com.ahmad.quizapp.entity.Question;

@Service
public class QuestionService {
    
    @Autowired
    private QuestionRepo questionRepo;
    
    public List<Question> getAllQuestions() {
        return questionRepo.findAll();
    }

}
