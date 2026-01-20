package com.juegodevocabulario.juego.dto;

import java.util.List;

public class QuestionDTO {

    private String text;
    private List<String> options;

    public QuestionDTO(String text, List<String> options) {
        this.text = text;
        this.options = options;
    }

    public String getText() {
        return text;
    }

    public List<String> getOptions() {
        return options;
    }
}
