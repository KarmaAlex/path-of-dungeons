package it.univaq.pathofdungeons.domain;

import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.entity.Entity;

public class Battle {
    private LinkedList<Entity> battlers;
    private int turns;

    public Battle(LinkedList<Entity> players, LinkedList<Entity> enemies){
        turns = 0;
        battlers = new LinkedList<>(players);
        battlers.addAll(enemies);
    }

    public int getTurns(){ return turns; }
    public void addTurn(){ turns++; }
    public LinkedList<Entity> getBattlers(){ return new LinkedList<>(battlers); }
    public void addBattler(Entity character){ battlers.add(character); }
    public void removeBattler(Entity character){ battlers.remove(character); }
}
