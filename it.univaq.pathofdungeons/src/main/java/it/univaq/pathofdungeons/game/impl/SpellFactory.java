package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.spells.Fireball;
import it.univaq.pathofdungeons.domain.spells.Spell;
import it.univaq.pathofdungeons.domain.spells.Spells;

public class SpellFactory{
    public static Spell getSpell(Spells spell){
        switch(spell){
            case FIREBALL:
                return new Fireball();
            default:
                return null;
        }
    }
}
