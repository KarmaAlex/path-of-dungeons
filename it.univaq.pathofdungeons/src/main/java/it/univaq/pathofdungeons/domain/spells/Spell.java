package it.univaq.pathofdungeons.domain.spells;

import java.util.Random;

import it.univaq.pathofdungeons.domain.effects.Effects;
import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.EntityStats;
import it.univaq.pathofdungeons.game.MissingTargetException;
import it.univaq.pathofdungeons.game.impl.EffectFactory;

public abstract class Spell {
    private int spellDamage;
    private Effects spellEffect;
    private int spellCost;
    private String name;

    public Spell(String name, Effects spellEffect, int spellDamage, int spellCost){ 
        this.spellEffect = spellEffect;
        this.spellDamage = spellDamage;
        this.spellCost = spellCost;
        this.name = name;
    }

    public int getDamage(){ return this.spellDamage; }
    public int getCost(){ return this.spellCost; }
    public Effects getEffect(){ return this.spellEffect; }

    public void applySpell(Entity source, Entity target) throws MissingTargetException {
        if(target == null) throw new MissingTargetException();
        float mult = 1;
        if(new Random().nextInt(100) < source.getStat(EntityStats.SPELLCRITCHANCE)) mult = 1.5f;
        target.updateStat(EntityStats.HEALTH, Math.min(-((int)((source.getStat(EntityStats.MAGICATTACK) + this.getDamage()) * mult) - target.getStat(EntityStats.MAGICDEFENCE)), -1));
    }

    protected void applySpellEffect(Entity target){
        EffectFactory.getEffect(this.getEffect()).apply(target);
    }

    @Override
    public String toString(){
        return this.name;
    }
}
