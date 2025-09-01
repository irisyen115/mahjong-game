package com.example.mahjong.rules;

import com.example.mahjong.hand.Hand;

public class StandardHandRule implements RuleEngine {

    @Override
    public boolean isWinningHand(Hand hand) {
        return hand.getTiles().size() % 3 == 2;
    }
    @Override
    public int getInitialHandSize() {
        return 13;
    }
}
