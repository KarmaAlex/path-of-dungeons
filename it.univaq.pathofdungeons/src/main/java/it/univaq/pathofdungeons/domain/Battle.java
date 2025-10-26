package it.univaq.pathofdungeons.domain;

import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.enemies.Enemy;
import it.univaq.pathofdungeons.domain.entity.player.Player;
import it.univaq.pathofdungeons.game.BattleService;
import it.univaq.pathofdungeons.game.impl.BattleServiceImpl;

public class Battle {
    private LinkedList<Player> players;
    private LinkedList<Enemy> enemies;
    private int turns;
    BattleService battleService;

    public Battle(LinkedList<Player> players, LinkedList<Enemy> enemies){
        this.turns = 0;
        this.players = new LinkedList<>(players);
        this.enemies = new LinkedList<>(enemies);
        this.battleService = new BattleServiceImpl(this);
    }

    public int getTurns(){ return this.turns; }
    public void addTurn(){ this.turns++; }
    public LinkedList<Player> getPlayers(){ return new LinkedList<>(players); }
    public LinkedList<Enemy> getEnemies(){ return new LinkedList<>(enemies); }
    public void removePlayer(Player player){ this.players.remove(player); }
    public void addEnemy(Enemy enemy){ this.enemies.add(enemy); }
    public void removeEnemy(Enemy enemy){ this.enemies.remove(enemy); }
    public void removeEntity(Entity entity){ this.enemies.remove(entity); this.players.remove(entity); }
    public BattleService getBattleService(){ return this.battleService; }
    public boolean isFinished(){ return this.enemies.size() < 1 || this.players.size() < 1; }
}
