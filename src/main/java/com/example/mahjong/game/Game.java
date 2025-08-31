package com.example.mahjong.game;

import com.example.mahjong.domain.Tile;
import com.example.mahjong.hand.Hand;
import com.example.mahjong.player.Player;
import com.example.mahjong.player.SimpleAI;
import com.example.mahjong.rules.RuleEngine;
import com.example.mahjong.rules.StandardHandRule;
import com.example.mahjong.wall.Wall;

import java.util.*;

public class Game {

    private final List<Player> players = new ArrayList<>();
    private final Wall wall = new Wall();
    private final RuleEngine ruleEngine = new StandardHandRule();

    public Game() {
        players.add(new SimpleAI("Player A"));
        players.add(new SimpleAI("Player B"));
        players.add(new SimpleAI("Player C"));
        players.add(new SimpleAI("Player D"));
    }

    public void start() {
// 發牌
        for (int i = 0; i < players.size(); i++) {
            Player p = players.get(i);
            for (int j = 0; j < 13; j++) {
                p.getHand().addTile(wall.draw());
            }
            if (i == 0) {
                p.getHand().addTile(wall.draw());
            }
            p.getHand().sort();
            System.out.println(p.getName() + " 初始牌: " + p.getHand());
        }

// 遊戲流程
        boolean finished = false;
        while (!finished) {
            for (Player p : players) {
                Tile drawn = wall.draw();
                if (drawn == null) {
                    System.out.println("牌牆用盡，遊戲結束");
                    finished = true;
                    break;
                }
                p.getHand().addTile(drawn);
                p.getHand().sort();
                System.out.println(p.getName() + " 摸牌: " + drawn);

                if (ruleEngine.isWinningHand(p.getHand())) {
                    System.out.println(p.getName() + " 自摸胡牌! 手牌: " + p.getHand());
                    finished = true;
                    break;
                }

                Tile discarded = p.discard();
                System.out.println(p.getName() + " 打出: " + discarded);
            }
        }
    }
}
