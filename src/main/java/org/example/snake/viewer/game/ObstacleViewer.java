package org.example.snake.viewer.game;

import org.example.snake.gui.GUI;
import org.example.snake.model.elements.Obstacle;

public class ObstacleViewer implements ElementViewer<Obstacle> {
    @Override
    public void draw(Obstacle obstacle, GUI gui) {
        gui.drawObstacle(obstacle.getPosition());
    }
}
