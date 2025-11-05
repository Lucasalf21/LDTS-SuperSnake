package org.example.snake.gui;

import com.googlecode.lanterna.TextColor;
import com.googlecode.lanterna.graphics.TextGraphics;
import com.googlecode.lanterna.screen.Screen;
import org.example.snake.model.Position;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.util.ArrayList;
import java.util.List;

public class GUILanternaTest {
    private Screen screen;
    private GUILanterna gui;
    private TextGraphics tg;

    @BeforeEach
    void setUp() {
        screen = Mockito.mock(Screen.class);
        tg = Mockito.mock(TextGraphics.class);

        Mockito.when(screen.newTextGraphics()).thenReturn(tg);

        gui = new GUILanterna(screen);
    }

    @Test
    void drawSnake() {
        List<Position> body = new ArrayList<>();
        body.add(new Position(1, 1));
        body.add(new Position(1, 2));
        body.add(new Position(1, 3));
        gui.drawSnake(body);

        Mockito.verify(tg, Mockito.times(3)).setForegroundColor(new TextColor.RGB(0, 255, 0));
        Mockito.verify(tg, Mockito.times(1)).putString(1, 2, "0");
        Mockito.verify(tg, Mockito.times(1)).putString(1, 3, "O");
        Mockito.verify(tg, Mockito.times(1)).putString(1, 4, "O");
    }

    @Test
    void drawText() {
        gui.drawText(new Position(1, 1), "Hello World", "#336699");

        Mockito.verify(tg, Mockito.times(1)).setForegroundColor(new TextColor.RGB(51, 102, 153));
        Mockito.verify(tg, Mockito.times(1)).putString(1, 1, "Hello World");
    }

    
}
