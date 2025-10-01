package it.univaq.pathofdungeons.domain.spells;

import it.univaq.pathofdungeons.domain.effects.Effects;

public class Fireball extends Spell{
    private static final int FIREBALL_DAMAGE = 20;
    private static final int FIREBALL_COST = 10;

    public Fireball(){
        super(Effects.BURN, FIREBALL_DAMAGE, FIREBALL_COST);
    }
}
