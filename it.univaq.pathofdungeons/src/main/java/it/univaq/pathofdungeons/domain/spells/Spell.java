package it.univaq.pathofdungeons.domain.spells;

import it.univaq.pathofdungeons.domain.effects.Effects;

public abstract class Spell {
    private int spellDamage;
    private Effects spellEffect;
    private int spellCost;

    public Spell(Effects spellEffect, int spellDamage, int spellCost){ 
        this.spellEffect = spellEffect;
        this.spellDamage = spellDamage;
        this.spellCost = spellCost;
    }

    public int getDamage(){ return this.spellDamage; }
    public int getCost(){ return this.spellCost; }
    public Effects getEffect(){ return this.spellEffect; }
}
