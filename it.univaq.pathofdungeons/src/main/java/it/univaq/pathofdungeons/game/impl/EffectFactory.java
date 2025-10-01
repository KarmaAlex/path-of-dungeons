package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.effects.Burn;
import it.univaq.pathofdungeons.domain.effects.Effect;
import it.univaq.pathofdungeons.domain.effects.Effects;
import it.univaq.pathofdungeons.domain.entity.Entity;

public class EffectFactory{
    public static Effect getEffect(Effects effect, Entity target){
        switch(effect){
            case BURN:
                return new Burn(target);
            default:
                return null;
        }
    }
}
