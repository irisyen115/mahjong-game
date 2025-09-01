package com.example.mahjong.game;

import com.example.mahjong.domain.Tile;
import com.example.mahjong.player.Player;
import com.example.mahjong.player.SimpleAI;
import com.example.mahjong.rules.RuleEngine;
import com.example.mahjong.rules.TaiwaneseRuleEngine;
import com.example.mahjong.wall.Wall;

import java.util.*;

public class Game {

    private final List<Player> players = new ArrayList<>();
    private final Wall wall = new Wall();
    private final RuleEngine ruleEngine;

    public Game(RuleEngine ruleEngine) {
        this.ruleEngine = ruleEngine;
        players.add(new SimpleAI("Player A"));
        players.add(new SimpleAI("Player B"));
        players.add(new SimpleAI("Player C"));
        players.add(new SimpleAI("Player D"));
    }

    public void start() {
        int initialSize = ruleEngine.getInitialHandSize();

        for (Player p : players) {
            for (int j = 0; j < initialSize; j++) {
                p.getHand().addTile(wall.draw());
            }
            p.getHand().sort();
            System.out.println(p.getName() + " 初始牌: " + p.getHand());
        }

        boolean finished = false;
        while (!finished) {
            for (Player p : players) {
                if (wall.remainingTiles() <= 1) {
                    System.out.println("牌牆剩餘牌不足，遊戲流局!");
                    for (Player pl : players) {
                        System.out.println(pl.getName()+" 手牌: "+pl.getHand());
                    }
                    finished = true;
                    break;
                }

                Tile drawn = wall.draw();
                p.getHand().addTile(drawn);
                p.getHand().sort();
                System.out.println(p.getName()+" 摸牌: "+drawn);

                if (ruleEngine.isWinningHand(p.getHand())) {
                    System.out.println(p.getName()+" 自摸胡牌! 手牌: "+p.getHand());
                    finished = true;
                    break;
                }

                Tile discarded = p.discard();
                System.out.println(p.getName()+" 打出: "+discarded);
            }
        }
    }
}
