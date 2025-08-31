package com.example.mahjong.wall;

import com.example.mahjong.domain.*;
import java.util.*;

public class Wall {

    private final List<Tile> tiles = new ArrayList<>();
    private int index = 0;

    public Wall() {
        buildWall();
        Collections.shuffle(tiles);
    }

    private void buildWall() {
        for (Suit suit : Suit.values()) {
            for (int i = 1; i <= 9; i++) {
                for (int j = 0; j < 4; j++) {
                    tiles.add(new Tile(TileKind.valueOf(suit.name()), i + suit.name()));
                }
            }
        }

        for (Wind w : Wind.values()) {
            for (int j = 0; j < 4; j++) {
                tiles.add(new Tile(TileKind.WIND, w.name()));
            }
        }
// 三元
        for (Dragon d : Dragon.values()) {
            for (int j = 0; j < 4; j++) {
                tiles.add(new Tile(TileKind.DRAGON, d.name()));
            }
        }
    }

    public Tile draw() {
        if (index >= tiles.size()) {
            return null;
        }
        return tiles.get(index++);
    }
}
