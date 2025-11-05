package org.example.snake.model.arena;

import org.example.snake.model.Score;
import org.example.snake.model.elements.Apple;
import org.example.snake.model.elements.Obstacle;
import org.example.snake.model.elements.Snake;

import java.util.ArrayList;
import java.util.List;

public class ArenaBuilderClassic extends ArenaBuilder {
    private final int width;
    private final int height;
    private final Score score;
    public ArenaBuilderClassic(int w, int h){
        width = w;
        height = h;
        score = new Score();
    }

    @Override
    public Arena createArena() {
        Arena arena = new Arena(getWidth(), getHeight());
        arena.setSnake(createSnake());
        arena.setObstacles(createBoundary());
        arena.setApples(createApples());
        arena.setScore(score);
        return arena;
    }
    @Override
    protected int getWidth(){
        return width;
    }

    @Override
    protected int getHeight(){
        return height;
    }

    @Override
    protected Snake createSnake(){
        return new Snake(10, 15, 15);
    }

    protected List<Obstacle> createBoundary(){
        List<Obstacle> boundary = new ArrayList<>();

        for(int x = 0; x < width; x++){
            boundary.add(new Obstacle(x, -1));
            boundary.add(new Obstacle(x, height - 1));
        }

        for(int y = 0; y < height; y++){
            boundary.add(new Obstacle(0, y));
            boundary.add(new Obstacle(width - 1, y));
        }

        return boundary;
    }

    @Override
    protected List<Apple> createApples(){
        return new ArrayList<>();
    }
}
