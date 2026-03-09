package com.microservice.quiz_service.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import com.microservice.quiz_service.Dao.QuizDao;
import com.microservice.quiz_service.entity.QuestionWrapper;
import com.microservice.quiz_service.entity.Quiz;
import com.microservice.quiz_service.entity.Response;
import com.microservice.quiz_service.feign.QuizInterface;

@Service
public class QuizService {

	@Autowired
	QuizDao quizDao;
	
	@Autowired
	QuizInterface quizInterface;
	
//	@Autowired
//	QuestionDao questionDao;

	public ResponseEntity<String> createQuiz(String category, int numQ, String title) {
		
		 // Use Pageable to enforce LIMIT
		Pageable pageable = PageRequest.of(0, numQ);
    	List<Integer> questions = quizInterface.getQuestionForQuiz(category, numQ).getBody();

	    Quiz quiz = new Quiz();
	    quiz.setTitle(title);
	    quiz.setQuestionIds(questions);

	    quizDao.save(quiz);

	    return new ResponseEntity<>("Success", HttpStatus.CREATED);

	}

	public ResponseEntity<List<QuestionWrapper>> getQuizQuestions(Integer id) {
		
		Quiz quiz=quizDao.findById(id).get();
		List<Integer> questionIds =quiz.getQuestionIds();
		ResponseEntity<List<QuestionWrapper>> questions= quizInterface.getQuestionsFromId(questionIds);
		return questions;
	}

	public ResponseEntity<Integer> calculateResult(Integer id, List<Response> responses) {
		
		ResponseEntity<Integer> score=quizInterface.getScore(responses);
		return score;
	}
	
	
}
