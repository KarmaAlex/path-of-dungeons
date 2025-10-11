package it.univaq.pathofdungeons.domain.entity;

import java.util.HashMap;
import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.effects.Effect;
import it.univaq.pathofdungeons.game.EntityService;

public abstract class Entity implements Comparable<Entity>{
    protected String name;

    protected HashMap<EntityStats, Integer> stats;
    
    protected LinkedList<Effect> onHitEffects;
    protected LinkedList<Effect> effects;

    protected EntityService entityService;

    public Entity(EntityService characterService){
        this.entityService = characterService;
        onHitEffects = new LinkedList<>();
        effects = new LinkedList<>();
        stats = new HashMap<>();
    }

    public String getName() { return name; }

    public void updateStat(EntityStats stat, int amount){
        System.out.println("attempting to update stat: " + stat);
        if(stat == EntityStats.HEALTH) updateHealth(amount);
        else if(stat == EntityStats.MANA) updateMana(amount); 
        else this.stats.put(stat, this.stats.get(stat) + amount);
    }

    public void setStat(EntityStats stat, int amount){
        this.stats.put(stat, amount);
    }

    public int getStat(EntityStats stat){
        return stats.get(stat);
    }

    private void updateHealth(int amount){ this.stats.put(EntityStats.HEALTH, Math.min(Math.max(this.stats.get(EntityStats.HEALTH) + amount, 0), this.stats.get(EntityStats.MAXHEALTH))); }

    private void updateMana(int amount){ this.stats.put(EntityStats.MANA, Math.min(Math.max(this.stats.get(EntityStats.MANA) + amount, 0), this.stats.get(EntityStats.MAXMANA))); }

    public LinkedList<Effect> getOnHitEffects() { return new LinkedList<>(onHitEffects); }

    public void addOnHitEffect(Effect effect) { onHitEffects.add(effect); }

    public void removeOnHitEffect(Effect effect) { onHitEffects.remove(effect); }

    public LinkedList<Effect> getEffects() { return new LinkedList<>(effects); }

    public void addEffect(Effect effect) { effects.add(effect); }

    public void removeEffect(Effect effect) { effects.remove(effect); }

    public EntityService getEntityService() { return entityService; }

    public void setName(String name){ this.name = name; }

    @Override
    public int compareTo(Entity e){
        return this.getStat(EntityStats.SPEED)-e.getStat(EntityStats.SPEED);
    }
}
