package com.example.mahjong.rules;

import com.example.mahjong.hand.Hand;

public class JapaneseRuleEngine implements RuleEngine {

    @Override
    public boolean isWinningHand(Hand hand) {
        // 判胡邏輯...
        return false; // placeholder
    }

    @Override
    public int getInitialHandSize() {
        return 13; // 日本麻將 13 張
    }
}
