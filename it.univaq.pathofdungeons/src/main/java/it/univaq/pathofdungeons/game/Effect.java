package it.univaq.pathofdungeons.game;

import it.univaq.pathofdungeons.domain.entity.Entity;

public abstract class Effect {
    public void resolve(Entity target){}
    public void apply(Entity target){}
    @Override
    public boolean equals(Object e){
        if (this.getClass().equals(e.getClass())) return true;
        return false;
    }
}
