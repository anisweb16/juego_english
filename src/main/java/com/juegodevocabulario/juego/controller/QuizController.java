package com.juegodevocabulario.juego.controller;

import com.juegodevocabulario.juego.dto.AnswerResponseDTO;
import com.juegodevocabulario.juego.dto.GameStatusDTO;
import com.juegodevocabulario.juego.dto.QuestionDTO;
import com.juegodevocabulario.juego.service.QuizService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/quiz")
public class QuizController {

    private final QuizService quizService;

    public QuizController(QuizService quizService) {
        this.quizService = quizService;
    }

    // GET for easy browser testing
    @GetMapping("/start")
    public String startGame() {
        return quizService.startGame();
    }

    @GetMapping("/question/{gameId}")
    public QuestionDTO getCurrentQuestion(@PathVariable String gameId) {
        return quizService.getCurrentQuestion(gameId);
    }

    @GetMapping("/answer/{gameId}/{optionIndex}")
    public AnswerResponseDTO submitAnswer(@PathVariable String gameId,
                                          @PathVariable int optionIndex) {
        return quizService.submitAnswer(gameId, optionIndex);
    }


    @GetMapping("/status/{gameId}")
    public GameStatusDTO getStatus(@PathVariable String gameId) {
        return quizService.getStatus(gameId);
    }
}
