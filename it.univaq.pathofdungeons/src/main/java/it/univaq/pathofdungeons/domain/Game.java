package it.univaq.pathofdungeons.domain;

import java.util.LinkedList;

import it.univaq.pathofdungeons.game.BattleService;

public class Game {
    Dungeon dungeon;
    LinkedList<Player> players;
    BattleService battleManager;
}
