package com.example.mahjong.domain;

import java.util.*;

public class TileCounter {
    private final Map<Tile, Integer> countMap = new HashMap<>();

    public TileCounter(List<Tile> tiles) {
        for (Tile t : tiles) {
            countMap.put(t, countMap.getOrDefault(t, 0) + 1);
        }
    }

    // 取得某張牌的數量
    public int get(Tile t) {
        return countMap.getOrDefault(t, 0);
    }

    // 安全減少 n 張牌，不刪除 key
    public void remove(Tile t, int n) {
        int current = countMap.getOrDefault(t, 0);
        if (current <= n) {
            // 將數量歸零，但保留 key
            countMap.put(t, 0);
        } else {
            countMap.put(t, current - n);
        }
    }

    // 安全增加 n 張牌
    public void add(Tile t, int n) {
        countMap.put(t, countMap.getOrDefault(t, 0) + n);
    }

    // 是否還有牌
    public boolean isEmpty() {
        for (int count : countMap.values()) {
            if (count > 0) return false;
        }
        return true;
    }

    // 是否包含某張牌（數量>0）
    public boolean contains(Tile t) {
        return get(t) > 0;
    }

    // 取得所有牌（包含數量為 0 的 key）
    public Set<Tile> keySet() {
        return countMap.keySet();
    }

    // 複製計數器（回溯用）
    public TileCounter copy() {
        TileCounter c = new TileCounter(Collections.emptyList());
        c.countMap.putAll(this.countMap);
        return c;
    }

    @Override
    public String toString() {
        return countMap.toString();
    }
}
