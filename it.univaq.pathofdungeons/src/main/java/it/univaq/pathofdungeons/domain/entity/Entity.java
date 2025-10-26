package it.univaq.pathofdungeons.domain.entity;

import java.util.HashMap;
import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.effects.Effect;
import it.univaq.pathofdungeons.domain.spells.Spell;
import it.univaq.pathofdungeons.game.EntityService;

public abstract class Entity implements Comparable<Entity>{
    private final static int MAX_SPELLS = 5;
    private String name;

    private HashMap<EntityStats, Integer> stats;
    
    private LinkedList<Effect> onHitEffects;
    private LinkedList<Effect> effects;
    private LinkedList<Spell> spells;

    private EntityService entityService;

    public Entity(EntityService characterService){
        this.entityService = characterService;
        onHitEffects = new LinkedList<>();
        effects = new LinkedList<>();
        stats = new HashMap<>();
        spells = new LinkedList<>();
    }

    public String getName() { return name; }

    public void updateStat(EntityStats stat, int amount){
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

    public LinkedList<Spell> getSpells(){ return new LinkedList<>(this.spells); }

    public boolean addSpell(Spell spell){
        if(this.spells.size() == MAX_SPELLS) return false;
        this.spells.add(spell);
        return true;
    }

    public void removeSpell(Spell spell){ spells.remove(spell); }

    @Override
    public int compareTo(Entity e){
        return this.getStat(EntityStats.SPEED)-e.getStat(EntityStats.SPEED);
    }

    @Override
    public String toString(){
        return this.name;
    }
}
