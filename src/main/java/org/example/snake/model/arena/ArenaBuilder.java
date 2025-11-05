package org.example.snake.model.arena;

import org.example.snake.model.elements.Apple;
import org.example.snake.model.elements.Obstacle;
import org.example.snake.model.elements.PowerUp;
import org.example.snake.model.elements.Snake;
import java.util.List;

public abstract class ArenaBuilder {

    public abstract Arena createArena();

    protected abstract int getWidth();

    protected abstract int getHeight();

    protected abstract Snake createSnake();

    protected abstract List<Apple> createApples();
}
