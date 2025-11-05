package org.example.snake.states;

import org.example.snake.controller.Controller;
import org.example.snake.controller.game.ArenaController;
import org.example.snake.model.arena.Arena;
import org.example.snake.viewer.Viewer;
import org.example.snake.viewer.game.GameViewer;

public class AdventureState extends State<Arena>{

    public AdventureState(Arena arena) {
        super(arena);
    }

    @Override
    protected Viewer<Arena> getViewer() {
        return new GameViewer(getModel());
    }

    @Override
    protected Controller<Arena> getController() {
        return new ArenaController(getModel());
    }
}
