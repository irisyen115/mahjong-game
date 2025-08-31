package com.example.mahjong.player;

import com.example.mahjong.domain.Tile;

public class SimpleAI extends Player {

    public SimpleAI(String name) {
        super(name);
    }

    @Override
    public Tile discard() {
// 簡單 AI: 丟最後一張
        if (getHand().getTiles().isEmpty()) {
            return null;
        }
        Tile tile = getHand().getTiles().get(getHand().getTiles().size() - 1);
        getHand().removeTile(tile);
        return tile;
    }
}
