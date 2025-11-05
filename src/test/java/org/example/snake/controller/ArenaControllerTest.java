package org.example.snake.controller;

import org.example.snake.SnakeGame;
import org.example.snake.controller.game.ArenaController;
import org.example.snake.controller.game.SnakeController;
import org.example.snake.gui.GUI;
import org.example.snake.model.Score;
import org.example.snake.model.arena.Arena;
import org.example.snake.model.elements.PowerDown;
import org.example.snake.model.elements.PowerUp;
import org.example.snake.model.elements.Snake;
import org.example.snake.states.AdventureState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

import static org.junit.jupiter.api.Assertions.assertEquals;


public class ArenaControllerTest {
    private ArenaController aController;
    private SnakeController sController;
    private Arena arena;
    private Snake snake;
    private Score score;
    private SnakeGame game;

    @BeforeEach
    void setUp() throws IOException, URISyntaxException, FontFormatException {
        arena = new Arena(20, 20);
        snake = new Snake(10, 15, 10);
        score = new Score();
        arena.setSnake(snake);
        arena.setScore(score);

        sController = new SnakeController(arena);
        aController = new ArenaController(arena);
        game = Mockito.mock(SnakeGame.class);
    }

    @Test
    void randomAppleAdded(){
        aController.randomApple();
        assertEquals(2, arena.getApples().size());
    }

    @Test
    void randomObstacleAdded(){
        aController.randomObstacle();
        assertEquals(1, arena.getObstacles().size());
    }

    @Test
    void randomPowerUpAdded(){
        aController.randomPowerUp();
        assertEquals(1, arena.getPowerUps().size());
    }

    @Test
    void randomPowerDownAdded(){
        aController.randomPowerDown();
        assertEquals(1, arena.getPowerDown().size());
    }

    @Test
    void appleAddedAfterEaten() throws IOException {
        arena.getApples().clear();
        aController.step(game, GUI.ACTION.NONE, 1000);
        assertEquals(1, arena.getApples().size());
    }

    @Test
    void obstacleAddedAfterEaten() throws IOException {
        Mockito.when(game.getState()).thenReturn(new AdventureState(arena));
        arena.getApples().clear();
        aController.step(game, GUI.ACTION.NONE, 1000);
        assertEquals(2, arena.getObstacles().size());
    }

    @Test
    void powerUpAddedAfterEaten() throws IOException {
        Mockito.when(game.getState()).thenReturn(new AdventureState(arena));
        arena.getApples().clear();
        arena.setAppleCounter(5);
        aController.step(game, GUI.ACTION.NONE, 1000);
        assertEquals(1, arena.getPowerUps().size());
    }

    @Test
    void powerDownAddedAfterPowerUpEaten() throws IOException {
        Mockito.when(game.getState()).thenReturn(new AdventureState(arena));
        PowerUp p = new PowerUp(11, 15);
        arena.addPowerUp(p);
        sController.move();
        aController.step(game, GUI.ACTION.NONE, 1000);
        assertEquals(1, arena.getPowerDown().size());
    }
}
