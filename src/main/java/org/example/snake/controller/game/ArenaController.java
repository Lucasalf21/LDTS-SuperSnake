package org.example.snake.controller.game;

import org.example.snake.SnakeGame;
import org.example.snake.gui.GUI;
import org.example.snake.model.menu.GameOver;
import org.example.snake.model.menu.Menu;
import org.example.snake.model.Position;
import org.example.snake.model.arena.Arena;
import org.example.snake.model.elements.Apple;
import org.example.snake.model.elements.Obstacle;
import org.example.snake.states.AdventureState;
import org.example.snake.model.elements.PowerDown;
import org.example.snake.model.elements.PowerUp;
import org.example.snake.states.GameOverMenuState;
import org.example.snake.states.MainMenuState;

import java.io.IOException;


public class ArenaController extends GameController{
    private final SnakeController snakeController;

    public ArenaController(Arena arena) {
        super(arena);
        this.snakeController = new SnakeController(arena);
        getModel().addApple(new Apple(12, 15));
    }

    @Override
    public void step(SnakeGame game, GUI.ACTION action, long time) throws IOException {
        if (action == GUI.ACTION.QUIT){
            game.setState(new MainMenuState(new Menu()));
        } else if (getModel().isGameOver()) {
            game.setState(new GameOverMenuState(new GameOver(game.getState())));
        } else {
            snakeController.step(game, action, time);
            if(getModel().getApples().isEmpty()) {
                randomApple();
                if(game.getState() instanceof AdventureState) {
                    randomObstacle();
                    randomObstacle();
                    if (getModel().getAppleCounter() == 5 && getModel().getPowerUps().isEmpty()) {
                        randomPowerUp();
                    }
                }
            }
            if(getModel().isPowerUpEaten()) {
                randomPowerDown();
                getModel().setPowerUpEaten(false);
            }
        }
    }

    public void randomApple(){
        int x = (int) (Math.random() * getModel().getWidth());
        int y = (int) (Math.random() * getModel().getHeight());
        Position applePosition = new Position(x, y);
        if (getModel().isObstacle(applePosition) || getModel().isSnake(applePosition)) {
            randomApple();
            return;
        }
        Apple a = new Apple(x, y);
        getModel().addApple(a);
    }

    public void randomObstacle(){
        int x = (int) (Math.random() * getModel().getWidth());
        int y = (int) (Math.random() * getModel().getHeight());
        Position obstaclePosition = new Position(x, y);
        Position nextHead = snakeController.calculateNewSegment(getModel().getSnake().getHead(), getModel().getSnake().getDirection());
        if (getModel().isObstacle(obstaclePosition) || getModel().isSnake(obstaclePosition) || obstaclePosition.equals(nextHead)){
            randomObstacle();
            return;
        }
        Obstacle o = new Obstacle(x, y);
        getModel().addObstacle(o);

    }
    
    public void randomPowerUp(){
        int x = (int) (Math.random() * getModel().getWidth());
        int y = (int) (Math.random() * getModel().getHeight());
        PowerUp p = new PowerUp(x,y);

        Position powerUpPosition = new Position(x, y);
        if (getModel().isObstacle(powerUpPosition) || getModel().isSnake(powerUpPosition)) {
            randomPowerUp();
            return;
        }
        getModel().addPowerUp(p);
    }

    public void randomPowerDown(){
        int x = (int) (Math.random() * getModel().getWidth());
        int y = (int) (Math.random() * getModel().getHeight());
        PowerDown d = new PowerDown(x,y);
        Position powerDownPosition = new Position(x, y);
        if (getModel().isObstacle(powerDownPosition) || getModel().getSnake().getHead().equals(powerDownPosition)) {
            randomPowerDown();
            return;
        }
        getModel().addPowerDown(d);
    }
}