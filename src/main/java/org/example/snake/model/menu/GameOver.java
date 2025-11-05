package org.example.snake.model.menu;

import org.example.snake.states.ClassicState;
import org.example.snake.states.State;

import java.util.Arrays;
import java.util.List;

public class GameOver {
    private final List<String> entries;
    private int currentEntry = 0;
    State previous;

    public GameOver(State previous) {
        this.previous = previous;
        this.entries = Arrays.asList("Retry", "Main Menu", "Exit");
    }

    public List<String> getEntries() {
        return entries;
    }

    public void nextEntry() {
        currentEntry++;
        if (currentEntry > this.entries.size() - 1)
            currentEntry = 0;
    }

    public void previousEntry() {
        currentEntry--;
        if (currentEntry < 0)
            currentEntry = this.entries.size() - 1;
    }

    public String getEntry(int i) {
        return entries.get(i);
    }

    public boolean isSelected(int i) {
        return currentEntry == i;
    }

    public boolean isSelectedRetry() {
        return isSelected(0);
    }

    public boolean isSelectedMainMenu() {
        return isSelected(1);
    }
    public boolean isSelectedExit() {
        return isSelected(2);
    }

    public boolean wasClassic(){
        return previous instanceof ClassicState;
    }
}