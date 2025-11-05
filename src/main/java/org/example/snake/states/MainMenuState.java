package org.example.snake.states;

import org.example.snake.controller.Controller;
import org.example.snake.controller.menu.MenuController;
import org.example.snake.model.menu.Menu;
import org.example.snake.viewer.Viewer;
import org.example.snake.viewer.menu.MenuViewer;

public class MainMenuState extends State<Menu>{
    public MainMenuState(Menu model) {
        super(model);
    }
    @Override
    protected Viewer<Menu> getViewer() {
        return new MenuViewer(getModel());
    }

    @Override
    protected Controller<Menu> getController() {
        return new MenuController(getModel());
    }
}
