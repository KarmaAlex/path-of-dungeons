package it.univaq.pathofdungeons.domain.effects;

import it.univaq.pathofdungeons.domain.entity.Entity;

public abstract class Effect {
    public Effect(Entity target){
        target.addEffect(this);
    }
    public void onTurnStart(Entity target){}
    public void onTurnEnd(Entity target){}
    @Override
    public boolean equals(Object e){
        if (this.getClass().equals(e.getClass())) return true;
        return false;
    }
}
