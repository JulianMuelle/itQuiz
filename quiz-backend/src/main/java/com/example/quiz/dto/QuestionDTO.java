package com.example.quiz.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class QuestionDTO {

    private Long id;

    private String text;

    private List<AnswerDTO> answers;
}
