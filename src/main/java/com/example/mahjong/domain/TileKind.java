package com.example.mahjong.domain;

public enum TileKind {
    CHARACTER, BAMBOO, DOT, WIND, DRAGON;

    public boolean isNumbered() {
        return this == CHARACTER || this == BAMBOO || this == DOT;
    }
}
