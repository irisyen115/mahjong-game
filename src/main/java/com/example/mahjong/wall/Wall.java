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
        for (TileKind suit : new TileKind[]{TileKind.BAMBOO, TileKind.DOT, TileKind.CHARACTER}) {
            for (int i = 1; i <= 9; i++) {
                for (int j = 0; j < 4; j++) {
                    tiles.add(new Tile(suit, i + suit.name()));
                }
            }
        }

        String[] winds = {"EAST", "SOUTH", "WEST", "NORTH"};
        for (String w : winds) {
            for (int j = 0; j < 4; j++) {
                tiles.add(new Tile(TileKind.WIND, w));
            }
        }

        String[] dragons = {"RED", "GREEN", "WHITE"};
        for (String d : dragons) {
            for (int j = 0; j < 4; j++) {
                tiles.add(new Tile(TileKind.DRAGON, d));
            }
        }
    }

    public Tile draw() {
        if (index >= tiles.size()) return null;
        return tiles.get(index++);
    }

    public int remainingTiles() {
        return tiles.size() - index;
    }
}
