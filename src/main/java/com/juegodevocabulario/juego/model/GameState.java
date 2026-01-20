package com.juegodevocabulario.juego.model;

public class GameState {

    private int currentQuestionIndex;
    private int score;
    private boolean gameOver;

    public GameState() {
        this.currentQuestionIndex = 0;
        this.score = 0;
        this.gameOver = false;
    }

    public int getCurrentQuestionIndex() {
        return currentQuestionIndex;
    }

    public void nextQuestion() {
        this.currentQuestionIndex++;
    }

    public int getScore() {
        return score;
    }

    public void increaseScore() {
        this.score++;
    }

    public boolean isGameOver() {
        return gameOver;
    }

    public void setGameOver(boolean gameOver) {
        this.gameOver = gameOver;
    }
}
