package com.microservice.quiz_service.Dao;

import org.springframework.data.jpa.repository.JpaRepository;

import com.microservice.quiz_service.entity.Quiz;



public interface QuizDao extends JpaRepository<Quiz, Integer> {

}
