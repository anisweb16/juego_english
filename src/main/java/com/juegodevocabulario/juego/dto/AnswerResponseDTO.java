package com.juegodevocabulario.juego.dto;

public class AnswerResponseDTO {

    private boolean correct;
    private int score;
    private boolean gameOver;
    private boolean finished;
    private String message;

    public AnswerResponseDTO(boolean correct, int score, boolean gameOver, boolean finished, String message) {
        this.correct = correct;
        this.score = score;
        this.gameOver = gameOver;
        this.finished = finished;
        this.message = message;
    }

    public boolean isCorrect() {
        return correct;
    }

    public int getScore() {
        return score;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public boolean isFinished() {
        return finished;
    }

    public String getMessage() {
        return message;
    }
}
