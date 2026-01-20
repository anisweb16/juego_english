package com.juegodevocabulario.juego.service;

import com.juegodevocabulario.juego.dto.AnswerResponseDTO;
import com.juegodevocabulario.juego.dto.GameStatusDTO;
import com.juegodevocabulario.juego.dto.QuestionDTO;

public interface QuizService {

    String startGame();

    QuestionDTO getCurrentQuestion(String gameId);

    AnswerResponseDTO submitAnswer(String gameId, int selectedOption);

    GameStatusDTO getStatus(String gameId);
}
