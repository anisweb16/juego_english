package com.juegodevocabulario.juego.dto;

public class GameStatusDTO {

    private String gameId;
    private int score;
    private int currentQuestionIndex;
    private int totalQuestions;
    private boolean gameOver;
    private boolean finished;

    public GameStatusDTO(String gameId, int score, int currentQuestionIndex, int totalQuestions, boolean gameOver, boolean finished) {
        this.gameId = gameId;
        this.score = score;
        this.currentQuestionIndex = currentQuestionIndex;
        this.totalQuestions = totalQuestions;
        this.gameOver = gameOver;
        this.finished = finished;
    }

    public String getGameId() {
        return gameId;
    }

    public int getScore() {
        return score;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public int getTotalQuestions() {
        return totalQuestions;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isFinished() {
        return finished;
    }
}
