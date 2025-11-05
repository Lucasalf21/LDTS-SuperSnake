package org.example.snake.controller;

import org.example.snake.SnakeGame;
import org.example.snake.controller.game.SnakeController;
import org.example.snake.gui.GUI;
import org.example.snake.model.Direction;
import org.example.snake.model.Position;
import org.example.snake.model.Score;
import org.example.snake.model.arena.Arena;
import org.example.snake.model.elements.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;
import java.util.ArrayList;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class SnakeControllerTest {
    private SnakeController controller;
    private Snake snake;
    private Arena arena;
    private Score score;

    @BeforeEach
    void setUp() {
        arena = new Arena(20, 20);
        snake = new Snake(5, 10, 10);
        score = new Score();
        arena.setSnake(snake);
        arena.setScore(score);

        controller = new SnakeController(arena);
    }

    @Test
    void moveRightEmpty() {
        controller.move();
        assertEquals(new Position(6, 10), snake.getHead());
    }

    @Test
    void moveRightApple() {
        Apple a = new Apple(6, 10);
        arena.addApple(a);
        controller.move();
        assertEquals(0, arena.getApples().size());
        assertEquals(4, snake.getBody().size());
        assertEquals(1, arena.getAppleCounter());
        assertEquals(100, arena.getScore().getScore());
    }

    @Test
    void moveRightObstacle(){
        Obstacle o = new Obstacle(6, 10);
        arena.addObstacle(o);
        controller.move();
        assertTrue(arena.isGameOver());
    }

    @Test
    void moveRightPowerUp(){
        PowerUp p = new PowerUp(6, 10);
        arena.addPowerUp(p);
        Obstacle o = new Obstacle(7, 10);
        arena.addObstacle(o);
        controller.move();
        assertEquals(0, arena.getPowerUps().size());
        assertEquals(0, arena.getObstacles().size());
    }

    @Test
    void moveRightPowerDown(){
        PowerDown p = new PowerDown(6, 10);
        arena.addPowerDown(p);
        Score s = new Score();
        s.setScore(500);
        arena.setScore(s);
        controller.move();
        assertEquals(0, arena.getPowerDown().size());
        assertEquals(0, arena.getScore().getScore());
    }

    @Test
    void moveUp(){
        snake.setDirection(Direction.UP);
        controller.move();
        assertEquals(new Position(5, 9), snake.getHead());
    }

    @Test
    void moveDown(){
        snake.setDirection(Direction.DOWN);
        controller.move();
        assertEquals(new Position(5, 11), snake.getHead());
    }

    @Test
    void moveLeftBlocked(){
        snake.setDirection(Direction.LEFT);
        controller.move();
        assertEquals(new Position(5, 10), snake.getHead());
    }

    @Test
    void moveLeftUnblocked(){
        snake.setDirection(Direction.UP);
        controller.move();
        snake.setDirection(Direction.LEFT);
        controller.move();
        assertEquals(new Position(4, 9), snake.getHead());
    }

    @Test
    void hitBody(){
        Apple a = new Apple(6, 10);
        arena.addApple(a);
        controller.move();
        snake.setDirection(Direction.UP);
        controller.move();
        snake.setDirection(Direction.LEFT);
        controller.move();
        snake.setDirection(Direction.DOWN);
        controller.move();
        assertTrue(arena.isGameOver());
    }

    @Test
    void goToOtherSideHorizontal(){
        snake = new Snake(19, 10, 10);
        arena.setSnake(snake);
        controller.move();
        assertEquals(new Position(0, 10), snake.getHead());
    }

    @Test
    void goToOtherSideVertical(){
        snake = new Snake(10, 19, 10);
        arena.setSnake(snake);
        snake.setDirection(Direction.DOWN);
        controller.move();
        assertEquals(new Position(10, 0), snake.getHead());
    }
}
