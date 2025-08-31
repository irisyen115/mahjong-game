package com.example.mahjong.player;

import com.example.mahjong.hand.Hand;
import com.example.mahjong.domain.Tile;

public class Player {

    private final String name;
    private final Hand hand = new Hand();

    public Player(String name) {
        this.name = name;
    }

    public String getName() {
        return name;
    }

    public Hand getHand() {
        return hand;
    }

    public Tile discard() {
        if (hand.getTiles().isEmpty()) {
            return null;
        }
        Tile tile = hand.getTiles().get(0);
        hand.removeTile(tile);
        return tile;
    }
}
