package com.microservice.question_service.Dao;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import com.microservice.question_service.entity.Question;



@Repository
public interface QuestionDao extends JpaRepository<Question, Integer> {

	List<Question> findByCategory(String category);
	// Recommended: Pageable handles LIMIT
    @Query(value = "SELECT q.id FROM question q WHERE q.category = :category ORDER BY RAND()", nativeQuery = true)
    List<Integer> findRandomQuestionsByCategory(@Param("category") String category, Pageable pageable);


}
