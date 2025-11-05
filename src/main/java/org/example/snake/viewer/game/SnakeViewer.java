package org.example.snake.viewer.game;


import org.example.snake.gui.GUI;
import org.example.snake.model.elements.Snake;

public class SnakeViewer  {

    public void draw(Snake snake, GUI gui) {
        gui.drawSnake(snake.getBody());
    }
}
