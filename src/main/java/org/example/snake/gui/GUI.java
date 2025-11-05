package org.example.snake.gui;

import org.example.snake.model.Position;

import java.io.IOException;
import java.util.List;

public interface GUI {
    ACTION getNextAction() throws IOException;

    void drawSnake(List<Position> position);

    void drawObstacle (Position position);

    void drawApple(Position position);
    void drawPowerUp(Position position);
    void drawPowerDown(Position position);
    void drawText(Position position, String text, String color);
    void drawScore(int score);
    void clear();

    void refresh() throws IOException;

    void close() throws IOException;

    enum ACTION {UP, RIGHT, DOWN, LEFT, NONE, QUIT, SELECT}

}
