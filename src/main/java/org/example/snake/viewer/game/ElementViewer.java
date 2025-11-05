package org.example.snake.viewer.game;
import org.example.snake.gui.GUI;
import org.example.snake.model.elements.Element;
public interface ElementViewer<T extends Element> {
    void draw(T element, GUI gui);
}
