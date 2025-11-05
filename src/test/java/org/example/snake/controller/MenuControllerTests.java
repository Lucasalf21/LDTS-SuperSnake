package org.example.snake.controller;

import org.example.snake.SnakeGame;
import org.example.snake.controller.menu.MenuController;
import org.example.snake.gui.GUI;
import org.example.snake.model.menu.Menu;
import org.example.snake.states.MainMenuState;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class MenuControllerTests {
    private Menu menu;
    private MenuController menuController;
    private SnakeGame game;

    @BeforeEach
    void setUp() throws IOException, URISyntaxException, FontFormatException {
        menu = new Menu();
        menuController = new MenuController(menu);
        game = Mockito.mock(SnakeGame.class);
        Mockito.when(game.getState()).thenReturn(new MainMenuState(menu));
    }

    @Test
    void numberOfEntries() {
        assertEquals(3, menu.getEntries().size());
    }

    @Test
    void moveUpFromTrivial() throws IOException {
        menuController.step(game, GUI.ACTION.UP, 1000);
        assertTrue(menu.isSelectedExit());
    }

    @Test
    void moveDownFromTrivial() throws IOException {
        menuController.step(game, GUI.ACTION.DOWN, 1000);
        assertTrue(menu.isSelectedAdventure());
    }

    @Test
    void moveUpFromAdventure() throws IOException {
        menu.nextEntry();
        menuController.step(game, GUI.ACTION.UP, 1000);
        assertTrue(menu.isSelectedTrivial());
    }

    @Test
    void moveDownFromAdventure() throws IOException {
        menu.nextEntry();
        menuController.step(game, GUI.ACTION.DOWN, 1000);
        assertTrue(menu.isSelectedExit());
    }

    @Test
    void moveUpFromExit() throws IOException {
        menu.previousEntry();
        menuController.step(game, GUI.ACTION.UP, 1000);
        assertTrue(menu.isSelectedAdventure());
    }

    @Test
    void moveDownFromExit() throws IOException {
        menu.previousEntry();
        menuController.step(game, GUI.ACTION.DOWN, 1000);
        assertTrue(menu.isSelectedTrivial());
    }
}
