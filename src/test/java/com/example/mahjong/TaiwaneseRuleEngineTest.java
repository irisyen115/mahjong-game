package com.example.mahjong;

import com.example.mahjong.domain.Tile;
import com.example.mahjong.domain.TileKind;
import com.example.mahjong.hand.Hand;
import com.example.mahjong.rules.TaiwaneseRuleEngine;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertTrue;

public class TaiwaneseRuleEngineTest {

    @Test
    void testWinningHand() {
        Hand hand = new Hand();

        hand.addTile(new Tile(TileKind.CHARACTER, "1"));
        hand.addTile(new Tile(TileKind.CHARACTER, "2"));
        hand.addTile(new Tile(TileKind.CHARACTER, "3"));
        hand.addTile(new Tile(TileKind.BAMBOO, "3"));
        hand.addTile(new Tile(TileKind.BAMBOO, "4"));
        hand.addTile(new Tile(TileKind.BAMBOO, "5"));
        hand.addTile(new Tile(TileKind.DOT, "6"));
        hand.addTile(new Tile(TileKind.DOT, "7"));
        hand.addTile(new Tile(TileKind.DOT, "8"));
        hand.addTile(new Tile(TileKind.CHARACTER, "5"));
        hand.addTile(new Tile(TileKind.CHARACTER, "5"));
        hand.addTile(new Tile(TileKind.CHARACTER, "5"));
        hand.addTile(new Tile(TileKind.BAMBOO, "7"));
        hand.addTile(new Tile(TileKind.BAMBOO, "7"));
        hand.addTile(new Tile(TileKind.BAMBOO, "7"));

        hand.addTile(new Tile(TileKind.DOT, "9"));
        hand.addTile(new Tile(TileKind.DOT, "9"));

        TaiwaneseRuleEngine engine = new TaiwaneseRuleEngine();
        boolean result = engine.isWinningHand(hand);
        assertTrue(result, "這副手牌應該能胡牌");
    }
}
