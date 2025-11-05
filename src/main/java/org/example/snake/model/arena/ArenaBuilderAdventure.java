package org.example.snake.model.arena;

import org.example.snake.model.Score;
import org.example.snake.model.elements.Apple;
import org.example.snake.model.elements.Obstacle;
import org.example.snake.model.elements.PowerUp;
import org.example.snake.model.elements.Snake;

import java.util.ArrayList;
import java.util.List;

public class ArenaBuilderAdventure extends ArenaBuilder{
    private final int width;
    private final int height;
    private final Score score;

    public ArenaBuilderAdventure(int w, int h) {
        width = w;
        height = h;
        score = new Score();
    }

    @Override
    public Arena createArena() {
        Arena arena = new Arena(getWidth(), getHeight());
        arena.setSnake(createSnake());
        arena.setApples(createApples());
        arena.setScore(score);
        return arena;
    }

    @Override
    protected int getWidth() {
        return width;
    }

    @Override
    protected int getHeight() {
        return height;
    }

    @Override
    protected Snake createSnake() {
        return new Snake(10,15, 10);
    }

    @Override
    protected List<Apple> createApples() {
        return new ArrayList<>();
    }
}
