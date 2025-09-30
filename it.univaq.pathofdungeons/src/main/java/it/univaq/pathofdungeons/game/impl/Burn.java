package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.EntityStats;
import it.univaq.pathofdungeons.game.Effect;

public class Burn extends Effect{
    private static final int BURN_DAMAGE = 10;
    private static final int BURN_DURATION = 5;

    private int turnsLeft;

    @Override
    public void apply(Entity target){
        target.addTurnEndEffect(this);
        turnsLeft = BURN_DURATION;
    }

    @Override
    public void resolve(Entity target){
        if(turnsLeft < 1){
            target.removeTurnEndEffect(this);
        }
        else{
            turnsLeft--;
            target.updateStat(EntityStats.HEALTH, -BURN_DAMAGE);
        }
    }
}
