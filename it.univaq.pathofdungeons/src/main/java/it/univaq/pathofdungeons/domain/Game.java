package it.univaq.pathofdungeons.domain;

import java.io.Serializable;
import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.dungeon.Dungeon;
import it.univaq.pathofdungeons.domain.entity.player.Player;
import it.univaq.pathofdungeons.game.BattleService;
import it.univaq.pathofdungeons.utils.FileLogger;

public class Game implements Serializable{
    Dungeon dungeon;
    LinkedList<Player> players;
    BattleService battleManager;

    public Game(LinkedList<Player> players, Dungeon dungeon){
        this.players = players;
        this.dungeon = dungeon;
        FileLogger.getInstance().info(String.format("Created game with %d players", players.size()));
    }

    public Dungeon getDungeon(){ return this.dungeon; }

    public LinkedList<Player> getPlayers(){ return this.players; }
}
