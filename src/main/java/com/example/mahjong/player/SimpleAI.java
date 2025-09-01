package com.example.mahjong.player;

import com.example.mahjong.domain.Tile;

public class SimpleAI extends Player {
    public SimpleAI(String name) { super(name); }

    @Override
    public Tile discard() {
        if (getHand().getTiles().isEmpty()) return null;
        Tile t = getHand().getTiles().get(getHand().getTiles().size()-1);
        getHand().removeTile(t);
        return t;
    }
}
