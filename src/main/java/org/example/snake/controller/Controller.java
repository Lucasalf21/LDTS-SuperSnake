package org.example.snake.controller;
import org.example.snake.SnakeGame;
import org.example.snake.gui.GUI;

import java.io.IOException;
public abstract class Controller<T> {
    private final T model;

    public Controller(T model) {
        this.model = model;
    }

    public T getModel() {
        return model;
    }

    public abstract void step(SnakeGame game, GUI.ACTION action, long time) throws IOException;
}
