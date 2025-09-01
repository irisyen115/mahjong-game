package com.example.mahjong.domain;

import java.util.Objects;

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

    public int getNumber() {
        if (!kind.isNumbered()) {
            throw new UnsupportedOperationException("非數字牌無法取 number: " + name);
        }
        // 從字串前綴解析數字
        String digits = name.replaceAll("\\D+", ""); // 去掉非數字
        if (digits.isEmpty()) {
            throw new IllegalArgumentException("Invalid tile name for numbered tile: " + name);
        }
        return Integer.parseInt(digits);
    }


    @Override
    public String toString() {
        return name;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (!(o instanceof Tile)) return false;
        Tile other = (Tile) o;
        return kind == other.kind && name.equals(other.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(kind, name);
    }
}
