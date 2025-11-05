package org.example.snake.controller.game;

import org.example.snake.SnakeGame;
import org.example.snake.gui.GUI;
import org.example.snake.model.Direction;
import org.example.snake.model.Position;
import org.example.snake.model.arena.Arena;
import org.example.snake.model.elements.Obstacle;
import org.example.snake.model.elements.PowerDown;

import java.io.IOException;

public class SnakeController extends GameController{

    public SnakeController(Arena arena) {
        super(arena);
    }

    @Override
    public void step(SnakeGame game, GUI.ACTION action, long time) throws IOException {
        getModel().getSnake().incrementFrameCounter();
        if(action == GUI.ACTION.UP) {
            if(getModel().getSnake().getDirection() != Direction.DOWN && getModel().getSnake().getDirection() != Direction.UP) {
                getModel().getSnake().setDirection(Direction.UP);
                move();
            }
        }
        else if(action == GUI.ACTION.DOWN) {
            if(getModel().getSnake().getDirection() != Direction.UP && getModel().getSnake().getDirection() != Direction.DOWN) {
                getModel().getSnake().setDirection(Direction.DOWN);
                move();
            }
        }
        else if(action == GUI.ACTION.LEFT) {
            if(getModel().getSnake().getDirection() != Direction.RIGHT && getModel().getSnake().getDirection() != Direction.LEFT) {
                getModel().getSnake().setDirection(Direction.LEFT);
                move();
            }
        }
        else if(action == GUI.ACTION.RIGHT) {
            if(getModel().getSnake().getDirection() != Direction.LEFT && getModel().getSnake().getDirection() != Direction.RIGHT) {
                getModel().getSnake().setDirection(Direction.RIGHT);
                move();
            }
        }
        if(getModel().getSnake().getFrameCounter() == getModel().getSnake().getSnakeSpeed()) move();
    }

    public void move() {
        // Move the head in the current direction
        Position head = getModel().getSnake().getHead();
        Position newHead = calculateNewSegment(head, getModel().getSnake().getDirection());
        if(newHead.getX() == -1) newHead.setX(getModel().getWidth() - 1);
        if(newHead.getY() == -1) newHead.setY(getModel().getHeight() - 1);
        if(newHead.getX() == getModel().getWidth()) newHead.setX(0);
        if(newHead.getY() == getModel().getHeight()) newHead.setY(0);

        // Checks if the snake will hit an obstacle or itself
        if(getModel().isObstacle(newHead) || getModel().isSnake(newHead)) {
            getModel().setGameOver();
            return;
        }

        // Insert the new head at the front of the body
        getModel().getSnake().getBody().add(0, newHead);

        // Checks if ate apple
        if (!getModel().isApple(newHead)) {
            getModel().getSnake().getBody().remove(getModel().getSnake().getBody().size() - 1);
        } else{
            getModel().getApples().remove(0);
            int currentCount = getModel().getAppleCounter();
            getModel().setAppleCounter(currentCount + 1);
            getModel().getScore().increase();
        }

        if(getModel().isPowerUp(newHead)){
            getModel().getPowerUps().remove(0);
            getModel().setAppleCounter(0);
            getModel().getObstacles().clear();
            getModel().setPowerUpEaten(true);
        }

        if(getModel().isPowerDown(newHead)){
            int size = getModel().getPowerDown().size() - 1;
            while(size > 0){
                if(getModel().getPowerDown().get(size).getPosition() == newHead){
                    break;
                }
                size --;
            }
            getModel().getPowerDown().remove(size);
            getModel().getScore().decrease();
        }

        getModel().getSnake().setFrameCounter(0);
    }

    public Position calculateNewSegment(Position currentPosition, Direction direction) {
        int x = currentPosition.getX();
        int y = currentPosition.getY();

        switch (direction) {
            case UP:
                y--;
                break;
            case DOWN:
                y++;
                break;
            case LEFT:
                x--;
                break;
            case RIGHT:
                x++;
                break;
        }
        return new Position(x, y);
    }
}
