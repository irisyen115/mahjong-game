package com.example.mahjong.player;

import com.example.mahjong.hand.Hand;
import com.example.mahjong.domain.Tile;

public abstract class Player {
    private final String name;
    private final Hand hand = new Hand();

    public Player(String name) { this.name = name; }
    public String getName() { return name; }
    public Hand getHand() { return hand; }
    public abstract Tile discard();
}
