package org.example.snake.viewer.game;

import org.example.snake.model.arena.Arena;
import org.example.snake.model.elements.Element;

import org.example.snake.viewer.Viewer;
import org.example.snake.gui.GUI;

import java.util.List;

public class GameViewer extends Viewer<Arena> {
    public GameViewer(Arena arena) {
        super(arena);
    }

    @Override
    public void drawElements(GUI gui) {
        new SnakeViewer().draw(getModel().getSnake(), gui);
        new ScoreViewer().draw(getModel().getScore(), gui);
        drawElements( getModel().getObstacles(), new ObstacleViewer(), gui);
        drawElements( getModel().getApples(), new AppleViewer(),gui);
        drawElements( getModel().getPowerUps(), new PowerUpViewer(),gui);
        drawElements( getModel().getPowerDown(), new PowerDownViewer(),gui);
    }

    private <T extends Element> void drawElements( List<T> elements, ElementViewer<T> viewer, GUI gui) {
        for (T element : elements)
            drawElement(gui, element, viewer);
    }

    private <T extends Element> void drawElement(GUI gui, T element, ElementViewer<T> viewer) {
        viewer.draw(element, gui);
    }
}
