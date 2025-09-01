package com.example.mahjong.rules;

import com.example.mahjong.hand.Hand;

public class HongKongRuleEngine implements RuleEngine {
    @Override
    public boolean isWinningHand(Hand hand) {
        // 實作香港麻將胡牌邏輯
        return false; // placeholder
    }
    @Override
    public int getInitialHandSize() {
        return 13; // 香港麻將初始牌數
    }
}