package com.example.mahjong;

import com.example.mahjong.game.Game;
import com.example.mahjong.rules.TaiwaneseRuleEngine;

public class MahjongGame {

    public static void main(String[] args) {
        Game game = new Game(new TaiwaneseRuleEngine());
        game.start();
    }
}
