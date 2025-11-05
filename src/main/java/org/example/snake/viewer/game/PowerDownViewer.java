package org.example.snake.viewer.game;

import org.example.snake.gui.GUI;
import org.example.snake.model.elements.PowerDown;

public class PowerDownViewer implements ElementViewer<PowerDown>{
    @Override
    public void draw(PowerDown powerDown, GUI gui) {
        gui.drawPowerDown(powerDown.getPosition());

    }
}
