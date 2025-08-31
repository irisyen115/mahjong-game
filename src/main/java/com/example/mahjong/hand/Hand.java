package com.example.mahjong.hand;

import com.example.mahjong.domain.Tile;
import java.util.*;

public class Hand {

    private final List<Tile> tiles = new ArrayList<>();

    public void addTile(Tile tile) {
        tiles.add(tile);
    }

    public void removeTile(Tile tile) {
        tiles.remove(tile);
    }

    public List<Tile> getTiles() {
        return Collections.unmodifiableList(tiles);
    }

    public void sort() {
        tiles.sort(Comparator.comparing(Tile::getName));
    }

    @Override
    public String toString() {
        return tiles.toString();
    }
}
