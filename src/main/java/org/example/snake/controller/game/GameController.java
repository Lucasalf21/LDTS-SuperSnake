package org.example.snake.controller.game;

import org.example.snake.controller.Controller;
import org.example.snake.model.arena.Arena;

public abstract class GameController extends Controller<Arena> {
    public GameController(Arena arena) {
        super(arena);
    }
}