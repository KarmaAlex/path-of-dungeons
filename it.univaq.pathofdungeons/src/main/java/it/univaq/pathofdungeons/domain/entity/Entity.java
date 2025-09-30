package it.univaq.pathofdungeons.domain.entity;

import java.util.HashMap;
import java.util.LinkedList;

import it.univaq.pathofdungeons.game.EntityService;
import it.univaq.pathofdungeons.game.Effect;

public abstract class Entity {
    protected String name;

    protected HashMap<EntityStats, Integer> stats;
    
    protected LinkedList<Effect> onHitEffects;
    protected LinkedList<Effect> turnEndEffects;

    protected EntityService characterService;

    public Entity(String name, EntityService characterService){
        this.name = name;
        this.characterService = characterService;
        onHitEffects = new LinkedList<>();
        turnEndEffects = new LinkedList<>();
    }

    public String getName() { return name; }

    public void updateStat(EntityStats stat, int amount){
        if(stat == EntityStats.HEALTH) updateHealth(amount);
        else if(stat == EntityStats.MANA) updateMana(amount); 
        else this.stats.put(stat, this.stats.get(stat) + amount);
    }

    public int getStat(EntityStats stat){
        return stats.get(stat);
    }

    private void updateHealth(int amount){ this.stats.put(EntityStats.HEALTH, Math.min(Math.max(this.stats.get(EntityStats.HEALTH) + amount, 0), this.stats.get(EntityStats.MAXHEALTH))); }

    private void updateMana(int amount){ this.stats.put(EntityStats.MANA, Math.min(Math.max(this.stats.get(EntityStats.MANA) + amount, 0), this.stats.get(EntityStats.MAXMANA))); }

    public LinkedList<Effect> getOnHitEffects() { return new LinkedList<>(onHitEffects); }

    public void addOnHitEffect(Effect effect) { onHitEffects.add(effect); }

    public void removeOnHitEffect(Effect effect) { onHitEffects.remove(effect); }

    public LinkedList<Effect> getTurnEndEffects() { return new LinkedList<>(turnEndEffects); }

    public void addTurnEndEffect(Effect effect) { turnEndEffects.add(effect); }

    public void removeTurnEndEffect(Effect effect) { turnEndEffects.remove(effect); }

    public EntityService getCharacterService() { return characterService; }
}
