package com.example.mahjong.rules;

import com.example.mahjong.hand.Hand;

public class JapaneseRuleEngine implements RuleEngine {

    @Override
    public boolean isWinningHand(Hand hand) {
        return false;
    }

    @Override
    public int getInitialHandSize() {
        return 13;
    }
}
