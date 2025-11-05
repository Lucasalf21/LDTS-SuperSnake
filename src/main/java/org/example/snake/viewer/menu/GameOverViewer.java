package org.example.snake.viewer.menu;

import org.example.snake.gui.GUI;
import org.example.snake.model.Position;
import org.example.snake.model.menu.GameOver;
import org.example.snake.model.menu.Menu;
import org.example.snake.viewer.Viewer;
import javax.swing.text.View;

public class GameOverViewer extends Viewer<GameOver> {
    public GameOverViewer(GameOver gameOver) {
        super(gameOver);
    }
    @Override
    protected void drawElements(GUI gui) {
        gui.drawText(new Position(5, 5), "Game Over!", "#8C2D19");
        for (int i = 0; i < getModel().getEntries().size(); i++)
            gui.drawText(
                    new Position(3, 8 + i),
                    getModel().getEntry(i),
                    getModel().isSelected(i) ? "#8c2d19" : "#FFFFFF");
    }
}
