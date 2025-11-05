package org.example.snake.viewer.menu;

import org.example.snake.gui.GUI;
import org.example.snake.model.Position;
import org.example.snake.model.menu.Menu;
import org.example.snake.viewer.Viewer;

public class MenuViewer extends Viewer<Menu> {
    public MenuViewer(Menu menu) {
        super(menu);
    }

    @Override
    protected void drawElements(GUI gui) {
        gui.drawText(new Position(5, 5), "Super", "#FFFFFF");
        gui.drawText(new Position(10,5), "Snake", "#00FF00");
        for (int i = 0; i < getModel().getEntries().size(); i++)
            gui.drawText(
                    new Position(3, 8 + i),
                    getModel().getEntry(i),
                    getModel().isSelected(i) ? "#abb0ff" : "#FFFFFF");
    }
}
