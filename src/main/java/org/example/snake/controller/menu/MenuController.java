package org.example.snake.controller.menu;

import org.example.snake.SnakeGame;
import org.example.snake.controller.Controller;
import org.example.snake.gui.GUI;
import org.example.snake.model.arena.ArenaBuilderAdventure;
import org.example.snake.model.arena.ArenaBuilderClassic;
import org.example.snake.model.menu.Menu;
import org.example.snake.states.AdventureState;
import org.example.snake.states.ClassicState;

import java.io.IOException;
public class MenuController extends Controller<Menu> {
    public MenuController(Menu menu) {
        super(menu);
    }
  
    @Override
    public void step(SnakeGame game, GUI.ACTION action, long time) throws IOException {
        switch (action) {
            case UP:
                getModel().previousEntry();
                break;
            case DOWN:
                getModel().nextEntry();
                break;
            case SELECT:
                if (getModel().isSelectedExit()){
                    game.setState(null);
                }
                if (getModel().isSelectedTrivial()){
                    game.setState(new ClassicState(new ArenaBuilderClassic(20, 20).createArena()));
                }
                if (getModel().isSelectedAdventure()){
                    game.setState(new AdventureState(new ArenaBuilderAdventure(20, 20).createArena()));
                }
        }
    }
}
