package com.example.mahjong.game;

import com.example.mahjong.player.Player;
import com.example.mahjong.wall.Wall;

import java.util.List;

public class GameContext {

    private final List<Player> players;
    private final Wall wall;

    public GameContext(List<Player> players, Wall wall) {
        this.players = players;
        this.wall = wall;
    }

    public List<Player> getPlayers() {
        return players;
    }

    public Wall getWall() {
        return wall;
    }
}
