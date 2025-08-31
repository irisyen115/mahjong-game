package com.example.mahjong.config;

import com.example.mahjong.rules.RuleEngine;
import com.example.mahjong.rules.StandardHandRule;

public class GameConfig {

    private boolean includeFlowers;
    private int players;
    private RuleEngine ruleEngine;

    private GameConfig(Builder builder) {
        this.includeFlowers = builder.includeFlowers;
        this.players = builder.players;
        this.ruleEngine = builder.ruleEngine;
    }

    public boolean isIncludeFlowers() {
        return includeFlowers;
    }

    public int getPlayers() {
        return players;
    }

    public RuleEngine getRuleEngine() {
        return ruleEngine;
    }

    public static Builder builder() {
        return new Builder();
    }

    public static class Builder {

        private boolean includeFlowers = true; // default
        private int players = 4; // default
        private RuleEngine ruleEngine = new StandardHandRule(); // default

        public Builder includeFlowers(boolean includeFlowers) {
            this.includeFlowers = includeFlowers;
            return this;
        }

        public Builder players(int players) {
            if (players < 2 || players > 4) {
                throw new IllegalArgumentException("Players must be between 2 and 4");
            }
            this.players = players;
            return this;
        }

        public Builder ruleEngine(RuleEngine ruleEngine) {
            this.ruleEngine = ruleEngine;
            return this;
        }

        public GameConfig build() {
            return new GameConfig(this);
        }
    }
}
