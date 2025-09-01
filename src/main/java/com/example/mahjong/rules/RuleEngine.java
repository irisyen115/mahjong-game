package com.example.mahjong.rules;

import com.example.mahjong.hand.Hand;

public interface RuleEngine {
    boolean isWinningHand(Hand hand);
    int getInitialHandSize();
}
