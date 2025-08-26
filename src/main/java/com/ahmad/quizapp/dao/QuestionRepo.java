package com.ahmad.quizapp.dao;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.ahmad.quizapp.entity.Question;

@Repository
public interface QuestionRepo extends JpaRepository<Question, Integer>{
    
}
