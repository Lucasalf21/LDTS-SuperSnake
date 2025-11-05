package org.example.snake.model.elements;

import org.example.snake.model.Direction;
import org.example.snake.model.Position;

import java.util.LinkedList;
import java.util.List;

public class Snake{
    private int snakeSpeed;
    private int frameCounter = 0;
    private Direction direction = Direction.RIGHT;
    private List<Position> body;

    public Direction getDirection() {
        return direction;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public Snake(int x, int y, int snakeSpeed) {
        body = new LinkedList<>();
        this.snakeSpeed = snakeSpeed;
        int size = 3;
        for (int i = 0; i < size; i++) {
            body.add(new Position(x - i, y));
        }
    }

    public List<Position> getBody() {
        return body;
    }

    public Position getHead() {
        return body.get(0);
    }

    public int getSnakeSpeed() {
        return snakeSpeed;
    }

    public int getFrameCounter() {
        return frameCounter;
    }

    public void setFrameCounter(int frameCounter) {
        this.frameCounter = frameCounter;
    }

    public void incrementFrameCounter(){
        this.frameCounter++;
    }
}
