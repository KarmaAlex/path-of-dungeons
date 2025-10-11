package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.effects.Burn;
import it.univaq.pathofdungeons.domain.effects.Defend;
import it.univaq.pathofdungeons.domain.effects.Effect;
import it.univaq.pathofdungeons.domain.effects.Effects;

public class EffectFactory{
    public static Effect getEffect(Effects effect){
        switch(effect){
            case BURN:
                return new Burn();
            case DEFEND:
                return new Defend();
            default:
                return null;
        }
    }
}
