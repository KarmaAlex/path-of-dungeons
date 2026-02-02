package it.univaq.pathofdungeons.domain.effects;

import it.univaq.pathofdungeons.domain.entity.Entity;

public abstract class Effect {
    private Effects effectType;
    private boolean stackable;
    private int duration;

    public Effect(Effects effect, boolean stackable){
        this.effectType = effect;
        this.stackable = stackable;
        this.duration = 0;
    }

    public Effect(Effects effect, boolean stackable, int dur){
        this(effect, stackable);
        this.duration = dur;
    }

    public void onTurnStart(Entity target){}

    public void onTurnEnd(Entity target){}

    public void apply(Entity target){

        target.addEffect(this);
        this.onApply(target);
    }

    public void onApply(Entity target){}

    public Effects getType(){ return this.effectType; }

    public int getDuration(){return this.duration;}

    public boolean isStackable(){ return stackable; }
}
