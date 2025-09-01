package com.example.mahjong.domain;

import java.util.*;

public class TileCounter {
    private final Map<Tile, Integer> countMap = new HashMap<>();

    public TileCounter(List<Tile> tiles) {
        for (Tile t : tiles) {
            countMap.put(t, countMap.getOrDefault(t, 0) + 1);
        }
    }

    public int get(Tile t) {
        return countMap.getOrDefault(t, 0);
    }

    public void remove(Tile t, int n) {
        int current = countMap.getOrDefault(t, 0);
        if (current <= n) {
            countMap.put(t, 0);
        } else {
            countMap.put(t, current - n);
        }
    }

    public void add(Tile t, int n) {
        countMap.put(t, countMap.getOrDefault(t, 0) + n);
    }

    public boolean isEmpty() {
        for (int count : countMap.values()) {
            if (count > 0) return false;
        }
        return true;
    }

    public boolean contains(Tile t) {
        return get(t) > 0;
    }

    public Set<Tile> keySet() {
        return countMap.keySet();
    }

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
