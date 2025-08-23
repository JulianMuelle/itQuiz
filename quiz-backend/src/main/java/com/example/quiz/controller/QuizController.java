package com.example.quiz.controller;

import com.example.quiz.dto.QuestionDTO;
import com.example.quiz.model.Question;
import com.example.quiz.service.QuizService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.ArrayList;
import java.util.List;


@RestController
@RequestMapping(path = "/api/quiz")
@CrossOrigin(origins = "http://localhost:4200") // Angular localhost erlauben
public class QuizController {

    private final QuizService quizService;

    // Constructor Injection
    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }


    //Endpunkt für 10 Fragen
    @GetMapping("/questions")
    public ResponseEntity<List<QuestionDTO>> getQuestions(){

        // Holen der 10 Fragen als DTOs vom Service
        List<QuestionDTO> questions = quizService.getQuestions();

        // Rückgabe als JSON mit Status 200 OK
        return ResponseEntity.ok(questions);
    }


}