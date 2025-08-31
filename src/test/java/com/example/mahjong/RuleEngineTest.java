package com.example.mahjong;

import com.example.mahjong.domain.Tile;
import com.example.mahjong.domain.TileKind;
import com.example.mahjong.hand.Hand;
import com.example.mahjong.rules.RuleEngine;
import com.example.mahjong.rules.StandardHandRule;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class RuleEngineTest {

    private RuleEngine ruleEngine;

    @BeforeEach
    void setup() {
        ruleEngine = new StandardHandRule();
    }

    @Test
    void testWinningHandSimplePair() {
        Hand hand = new Hand();
        hand.addTile(new Tile(TileKind.CHARACTER, "1CHARACTER"));
        hand.addTile(new Tile(TileKind.CHARACTER, "1CHARACTER"));

        assertTrue(ruleEngine.isWinningHand(hand), "單純一對，因規則暫時只檢查 (n % 3 == 2)，應視為胡牌");
    }

    @Test
    void testNonWinningHand() {
        Hand hand = new Hand();
        hand.addTile(new Tile(TileKind.BAMBOO, "1BAMBOO"));

        assertFalse(ruleEngine.isWinningHand(hand), "單張牌不應胡");
    }
}
