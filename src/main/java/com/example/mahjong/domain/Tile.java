package com.example.mahjong.domain;

public class Tile {

    private final TileKind kind;
    private final String name;

    public Tile(TileKind kind, String name) {
        this.kind = kind;
        this.name = name;
    }

    public TileKind getKind() {
        return kind;
    }

    public String getName() {
        return name;
    }

    @Override
    public String toString() {
        return name;
    }
}
