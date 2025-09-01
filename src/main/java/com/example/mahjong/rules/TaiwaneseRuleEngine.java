package com.example.mahjong.rules;

import com.example.mahjong.hand.Hand;
import com.example.mahjong.domain.Tile;
import com.example.mahjong.domain.TileCounter;
import java.util.*;

public class TaiwaneseRuleEngine implements RuleEngine {

    @Override
    public boolean isWinningHand(Hand hand) {
        List<Tile> tiles = hand.getTiles();
        if (tiles.size() % 3 != 2) return false;

        TileCounter counter = new TileCounter(tiles);
        Map<String, Boolean> memo = new HashMap<>();

        // 嘗試每一對作為雀頭
        for (Tile t : counter.keySet()) {
            if (counter.get(t) >= 2) {
                counter.remove(t, 2); // 移除對子
                if (canFormMelds(counter, memo)) return true;
                counter.add(t, 2); // 回溯
            }
        }

        return false;
    }

    @Override
    public int getInitialHandSize() {
        return 16;
    }

    private boolean canFormMelds(TileCounter counter, Map<String, Boolean> memo) {
        if (counter.isEmpty()) return true;

        String key = counter.toString();
        if (memo.containsKey(key)) return memo.get(key);

        for (Tile first : counter.keySet()) {
            // 嘗試刻子
            if (counter.get(first) >= 3) {
                counter.remove(first, 3);
                if (canFormMelds(counter, memo)) {
                    counter.add(first, 3); // 回溯
                    memo.put(key, true);
                    return true;
                }
                counter.add(first, 3); // 回溯
            }

            // 嘗試順子（僅限萬筒條）
            if (first.getKind().isNumbered()) {
                int val = first.getNumber();
                String kind = first.getKind().name();

                Tile second = new Tile(first.getKind(), kind + (val + 1));
                Tile third = new Tile(first.getKind(), kind + (val + 2));

                if (counter.get(second) > 0 && counter.get(third) > 0) {
                    counter.remove(first, 1);
                    counter.remove(second, 1);
                    counter.remove(third, 1);

                    if (canFormMelds(counter, memo)) {
                        counter.add(first, 1);
                        counter.add(second, 1);
                        counter.add(third, 1);
                        memo.put(key, true);
                        return true;
                    }

                    counter.add(first, 1);
                    counter.add(second, 1);
                    counter.add(third, 1); // 回溯
                }
            }
        }

        memo.put(key, false);
        return false;
    }
}
