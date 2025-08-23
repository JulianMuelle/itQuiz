package com.example.quiz.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class AnswerDTO {

    private Long id;
    private String text;
    private boolean correct;

}
