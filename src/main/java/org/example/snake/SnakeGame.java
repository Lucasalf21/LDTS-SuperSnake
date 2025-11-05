package org.example.snake;

import org.example.snake.gui.GUILanterna;
import org.example.snake.model.arena.ArenaBuilderClassic;
import org.example.snake.states.MainMenuState;
import org.example.snake.states.State;
import org.example.snake.model.menu.Menu;

import java.awt.*;
import java.io.IOException;
import java.net.URISyntaxException;

public class SnakeGame {

    private ArenaBuilderClassic arenaBuilder = new ArenaBuilderClassic(20, 20);
    private State state;
    private final GUILanterna gui;
    public static void main(String[] args) throws IOException, URISyntaxException, FontFormatException {
        new SnakeGame().start();
    }

    public void setState(State state) {
        this.state = state;
    }
    public State getState() {
        return state;
    }
    public SnakeGame() throws IOException, URISyntaxException, FontFormatException {
        this.gui = new GUILanterna(20, 23);
        this.state = new MainMenuState(new Menu());
    }

    private void start() throws IOException {
        int FPS = 60;

        int frameTime = 1000 / FPS;


        while (this.state != null) {
            long startTime = System.currentTimeMillis();

            state.step(this, gui, startTime);

            long elapsedTime = System.currentTimeMillis() - startTime;
            long sleepTime = frameTime - elapsedTime;

            try {
                if (sleepTime > 0) Thread.sleep(sleepTime);
            } catch (InterruptedException e) {
            }
        }

        gui.close();
    }
}