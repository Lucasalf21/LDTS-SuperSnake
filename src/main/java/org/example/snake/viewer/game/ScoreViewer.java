package org.example.snake.viewer.game;

import org.example.snake.gui.GUI;
import org.example.snake.model.Score;

public class ScoreViewer {
    public void draw(Score score, GUI gui) {gui.drawScore(score.getScore());}
}
