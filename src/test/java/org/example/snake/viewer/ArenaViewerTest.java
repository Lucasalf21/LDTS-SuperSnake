package org.example.snake.viewer;

import org.example.snake.gui.GUI;
import org.example.snake.model.Position;
import org.example.snake.model.Score;
import org.example.snake.model.arena.Arena;
import org.example.snake.model.elements.*;
import org.example.snake.viewer.game.GameViewer;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.io.IOException;
import java.util.Arrays;

public class ArenaViewerTest {
    private GUI gui;
    private GameViewer viewer;
    private Arena arena;

    private Score score;

    @BeforeEach
    void setUp() {
        arena = new Arena(20, 20);
        gui = Mockito.mock(GUI.class);
        viewer = new GameViewer(arena);
        score = new Score();

        arena.setObstacles(Arrays.asList(new Obstacle(1, 2), new Obstacle(2, 3), new Obstacle(3, 4)));
        arena.setSnake(new Snake(10, 15, 10));
        arena.setScore(score);
        arena.setApples(Arrays.asList(new Apple(1, 5), new Apple(5, 8)));
        arena.setPowerDowns(Arrays.asList(new PowerDown(2, 6), new PowerDown(4, 9)));
        arena.setPowerUps(Arrays.asList(new PowerUp(13, 10), new PowerUp(12, 11)));
    }

    @Test
    void drawObstacles() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawObstacle(new Position(1, 2));
        Mockito.verify(gui, Mockito.times(1)).drawObstacle(new Position(2, 3));
        Mockito.verify(gui, Mockito.times(1)).drawObstacle(new Position(3, 4));
        Mockito.verify(gui, Mockito.times(3)).drawObstacle(Mockito.any(Position.class));
    }

    @Test
    void drawSnake() throws IOException {
        viewer.draw(gui);
        Mockito.verify(gui, Mockito.times(1)).drawSnake(arena.getSnake().getBody());
        Mockito.verify(gui, Mockito.times(1)).drawSnake(Mockito.anyList());
    }

    @Test
    void drawScore() throws IOException {
        viewer.draw(gui);
        Mockito.verify(gui, Mockito.times(1)).drawScore(score.getScore());
        Mockito.verify(gui, Mockito.times(1)).drawScore(Mockito.anyInt());
    }

    @Test
    void drawApples() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawApple(new Position(1, 5));
        Mockito.verify(gui, Mockito.times(1)).drawApple(new Position(5, 8));
        Mockito.verify(gui, Mockito.times(2)).drawApple(Mockito.any(Position.class));
    }

    @Test
    void drawPowerDowns() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawPowerDown(new Position(2, 6));
        Mockito.verify(gui, Mockito.times(1)).drawPowerDown(new Position(4, 9));
        Mockito.verify(gui, Mockito.times(2)).drawPowerDown(Mockito.any(Position.class));
    }

    @Test
    void drawPowerUps() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).drawPowerUp(new Position(13, 10));
        Mockito.verify(gui, Mockito.times(1)).drawPowerUp(new Position(12, 11));
        Mockito.verify(gui, Mockito.times(2)).drawPowerUp(Mockito.any(Position.class));
    }

    @Test
    void refreshAndClear() throws IOException {
        viewer.draw(gui);

        Mockito.verify(gui, Mockito.times(1)).clear();
        Mockito.verify(gui, Mockito.times(1)).refresh();
    }
}
