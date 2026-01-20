package com.juegodevocabulario.juego.service;

import com.juegodevocabulario.juego.data.QuestionData;
import com.juegodevocabulario.juego.dto.AnswerResponseDTO;
import com.juegodevocabulario.juego.dto.GameStatusDTO;
import com.juegodevocabulario.juego.dto.QuestionDTO;
import com.juegodevocabulario.juego.model.GameState;
import com.juegodevocabulario.juego.model.Question;
import org.springframework.stereotype.Service;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@Service
public class QuizServiceImpl implements QuizService {

    private final List<Question> questions = QuestionData.getQuestions();
    private final Map<String, GameState> games = new HashMap<>();

    @Override
    public String startGame() {
        String gameId = UUID.randomUUID().toString();
        games.put(gameId, new GameState());
        return gameId;
    }

    @Override
    public QuestionDTO getCurrentQuestion(String gameId) {
        GameState gameState = games.get(gameId);
        if (gameState == null || gameState.isGameOver()) {
            return null;
        }

        // If finished (no more questions), return null
        if (gameState.getCurrentQuestionIndex() >= questions.size()) {
            return null;
        }

        Question question = questions.get(gameState.getCurrentQuestionIndex());
        return new QuestionDTO(question.getText(), question.getOptions());
    }

    @Override
    public AnswerResponseDTO submitAnswer(String gameId, int selectedOption) {
        GameState gameState = games.get(gameId);

        if (gameState == null) {
            return new AnswerResponseDTO(false, 0, true, false, "Invalid gameId.");
        }

        if (gameState.isGameOver()) {
            boolean finished = gameState.getCurrentQuestionIndex() >= questions.size();
            return new AnswerResponseDTO(false, gameState.getScore(), true, finished, "Game is already over.");
        }

        // If already finished
        if (gameState.getCurrentQuestionIndex() >= questions.size()) {
            gameState.setGameOver(true);
            return new AnswerResponseDTO(true, gameState.getScore(), true, true, "You already finished the game!");
        }

        Question question = questions.get(gameState.getCurrentQuestionIndex());

        // Correct
        if (question.getCorrectOptionIndex() == selectedOption) {
            gameState.increaseScore();
            gameState.nextQuestion();

            boolean finished = gameState.getCurrentQuestionIndex() >= questions.size();
            if (finished) {
                gameState.setGameOver(true);
                return new AnswerResponseDTO(true, gameState.getScore(), true, true, "Correct! You won!");
            }

            return new AnswerResponseDTO(true, gameState.getScore(), false, false, "Correct!");
        }

        // Incorrect -> game over
        gameState.setGameOver(true);
        return new AnswerResponseDTO(false, gameState.getScore(), true, false, "Wrong answer. Game Over.");
    }

    @Override
    public GameStatusDTO getStatus(String gameId) {
        GameState gameState = games.get(gameId);

        if (gameState == null) {
            return new GameStatusDTO(gameId, 0, 0, questions.size(), true, false);
        }

        boolean finished = gameState.getCurrentQuestionIndex() >= questions.size();
        return new GameStatusDTO(
                gameId,
                gameState.getScore(),
                gameState.getCurrentQuestionIndex(),
                questions.size(),
                gameState.isGameOver(),
                finished
        );
    }
}
