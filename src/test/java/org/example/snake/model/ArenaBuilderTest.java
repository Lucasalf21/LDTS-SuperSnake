package org.example.snake.model;

import org.example.snake.model.arena.Arena;
import org.example.snake.model.arena.ArenaBuilderAdventure;
import org.example.snake.model.arena.ArenaBuilderClassic;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class ArenaBuilderTest {
    private Arena trivialArena;
    private Arena adventureArena;
    private ArenaBuilderClassic trivialBuilder;
    private ArenaBuilderAdventure adventureBuilder;

    @BeforeEach
    void setUp() {
        trivialBuilder = new ArenaBuilderClassic(20, 20);
        adventureBuilder = new ArenaBuilderAdventure(20, 20);
        trivialArena = trivialBuilder.createArena();
        adventureArena = adventureBuilder.createArena();
    }

    @Test
    void createTrivial() {
        assertEquals(2 * trivialArena.getWidth() + 2 * trivialArena.getHeight(), trivialArena.getObstacles().size());
    }

    @Test
    void createAdventure() {
        assertEquals(0, adventureArena.getObstacles().size());
    }
}
