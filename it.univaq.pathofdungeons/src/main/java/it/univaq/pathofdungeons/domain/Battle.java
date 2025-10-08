package it.univaq.pathofdungeons.domain;

import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.enemies.Enemy;
import it.univaq.pathofdungeons.domain.entity.player.Player;

public class Battle {
    private LinkedList<Player> players;
    private LinkedList<Enemy> enemies;
    private int turns;

    public Battle(LinkedList<Entity> players, LinkedList<Entity> enemies){
        turns = 0;
        players = new LinkedList<>(players);
        enemies = new LinkedList<>(enemies);
    }

    public int getTurns(){ return this.turns; }
    public void addTurn(){ this.turns++; }
    public void removePlayer(Player player){ this.players.remove(player); }
    public void addEnemy(Enemy enemy){ this.enemies.add(enemy); }
    public void removeEnemy(Enemy enemy){ this.enemies.remove(enemy); }
}
