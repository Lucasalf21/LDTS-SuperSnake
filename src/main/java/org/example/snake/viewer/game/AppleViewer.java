package org.example.snake.viewer.game;

import org.example.snake.gui.GUI;
import org.example.snake.model.elements.Apple;

public class AppleViewer implements ElementViewer<Apple> {
    @Override
    public void draw(Apple apple, GUI gui) {
        gui.drawApple(apple.getPosition());
    }
}
