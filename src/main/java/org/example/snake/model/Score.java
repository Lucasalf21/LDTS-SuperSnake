package org.example.snake.model;

public class Score {
    private int score;

    public Score() {

    }

    public void setScore(int score) {
        this.score = score;
    }

    public void increase() {
        this.score += 100;
    }

    public void decrease(){
        this.score -= 500;
    }

    public int getScore() {
        return score;
    }
}
