package com.example.mahjong;

import com.example.mahjong.game.Game;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class GameTest {

    @Test
    void testGameStartDoesNotThrow() {
        Game game = new Game();
        assertDoesNotThrow(game::start, "Game.start() 應該能正常執行不拋出例外");
    }
}
