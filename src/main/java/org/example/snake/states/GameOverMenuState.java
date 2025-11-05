package org.example.snake.states;

import org.example.snake.controller.Controller;
import org.example.snake.controller.menu.GameOverController;
import org.example.snake.model.menu.GameOver;
import org.example.snake.viewer.Viewer;
import org.example.snake.viewer.menu.GameOverViewer;

public class GameOverMenuState extends State<GameOver>{
    public GameOverMenuState(GameOver model) {
        super(model);
    }

    @Override
    protected Viewer<GameOver> getViewer() {
        return new GameOverViewer(getModel());
    }

    @Override
    protected Controller<GameOver> getController() {
        return new GameOverController(getModel());
    }
}
