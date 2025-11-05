package org.example.snake.viewer.game;

import org.example.snake.gui.GUI;
import org.example.snake.model.elements.PowerUp;

public class PowerUpViewer implements ElementViewer<PowerUp>{

    @Override
    public void draw(PowerUp powerUp, GUI gui) {
        gui.drawPowerUp(powerUp.getPosition());
    }
}
