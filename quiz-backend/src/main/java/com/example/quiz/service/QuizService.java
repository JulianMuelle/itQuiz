package com.example.quiz.service;

import com.example.quiz.dto.AnswerDTO;
import com.example.quiz.dto.QuestionDTO;
import com.example.quiz.model.Question;
import com.example.quiz.repository.QuizRepository;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class QuizService {

    private final QuizRepository questionRepo;

    // Service-Constructor
    public QuizService(QuizRepository questionRepo) {
        this.questionRepo = questionRepo;
    }

    public List<QuestionDTO> getQuestions() {

        List<Question> questions = questionRepo.find10RandomQuestions();

        // Ausgabe in der Konsole zur Prüfung
        System.out.println("Anzahl gefundener Fragen: " + questions.size());
        for (Question q : questions) {
            System.out.println("Frage: " + q.getText());
            System.out.println("Anzahl Antworten: " + q.getAnswers().size());
            q.getAnswers().forEach(a ->
                    System.out.println("Antwort: " + a.getText() + ", korrekt: " + a.getCorrect())
            );
        }


        // DTO bauen
        return questions.stream()
                .map(q -> {
                    List<AnswerDTO> answerDTOs = q.getAnswers().stream()
                            .map(a -> new AnswerDTO(a.getId(), a.getText(), a.getCorrect()))
                            .collect(Collectors.toList());
                    return new QuestionDTO(q.getId(), q.getText(), answerDTOs);
                })
                .collect(Collectors.toList());
    }
}


