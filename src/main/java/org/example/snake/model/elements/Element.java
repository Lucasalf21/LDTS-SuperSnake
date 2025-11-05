package org.example.snake.model.elements;

import org.example.snake.model.Position;
import org.example.snake.model.Direction;

public abstract class Element {
    private Position position;
    private Direction direction = Direction.RIGHT;
    public Element(int x, int y) {
        this.position = new Position(x, y);
    }

    public void setPosition(Position position) {
        this.position = position;
    }

    public void setDirection(Direction direction) {
        this.direction = direction;
    }

    public Position getPosition() {
        return this.position;
    }

    public Direction getDirection() {
        return direction;
    }

    /*public void move() {          //TODO: move to controller
        switch (this.direction) {
            case UP:
                this.position.setY(this.position.getY() - 1);
                break;
            case DOWN:
                this.position.setY(this.position.getY() + 1);
                break;
            case LEFT:
                this.position.setX(this.position.getX() - 1);
                break;
            case RIGHT:
                this.position.setX(this.position.getX() + 1);
                break;
        }
    }*/
}

