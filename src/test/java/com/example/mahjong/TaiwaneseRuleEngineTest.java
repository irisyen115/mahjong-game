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
        // 使用你的 Hand 空建構子
        Hand hand = new Hand();

        hand.addTile(new Tile(TileKind.CHARACTER, "1"));
        hand.addTile(new Tile(TileKind.CHARACTER, "2"));
        hand.addTile(new Tile(TileKind.CHARACTER, "3")); // 順子1-2-3
        hand.addTile(new Tile(TileKind.BAMBOO, "3"));
        hand.addTile(new Tile(TileKind.BAMBOO, "4"));
        hand.addTile(new Tile(TileKind.BAMBOO, "5")); // 順子3-4-5
        hand.addTile(new Tile(TileKind.DOT, "6"));
        hand.addTile(new Tile(TileKind.DOT, "7"));
        hand.addTile(new Tile(TileKind.DOT, "8")); // 順子6-7-8
        hand.addTile(new Tile(TileKind.CHARACTER, "5"));
        hand.addTile(new Tile(TileKind.CHARACTER, "5"));
        hand.addTile(new Tile(TileKind.CHARACTER, "5")); // 刻子5-5-5
        hand.addTile(new Tile(TileKind.BAMBOO, "7"));
        hand.addTile(new Tile(TileKind.BAMBOO, "7"));
        hand.addTile(new Tile(TileKind.BAMBOO, "7")); // 刻子7-7-7

        // 一對眼睛
        hand.addTile(new Tile(TileKind.DOT, "9"));
        hand.addTile(new Tile(TileKind.DOT, "9")); // 眼睛9-9

        // 呼叫你 Hand 裡的 isWinningHand 方法
        TaiwaneseRuleEngine engine = new TaiwaneseRuleEngine();
        boolean result = engine.isWinningHand(hand);
        assertTrue(result, "這副手牌應該能胡牌");
    }
}
