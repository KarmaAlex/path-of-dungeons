package it.univaq.pathofdungeons.domain.effects;

import java.io.Serializable;

import it.univaq.pathofdungeons.domain.entity.Entity;

public abstract class Effect implements Serializable{
    private Effects effectType;
    private boolean stackable;
    private int duration;

    protected Effect(Effects effect, boolean stackable){
        this.effectType = effect;
        this.stackable = stackable;
        this.duration = 0;
    }

    protected Effect(Effects effect, boolean stackable, int dur){
        this(effect, stackable);
        this.duration = dur;
    }

    public void onTurnStart(Entity target){}

    public void onTurnEnd(Entity target){}

    public int onDamageTaken(Entity target, int amount, boolean physical){return amount;}

    public void apply(Entity source, Entity target){

        target.addEffect(this);
        this.onApply(source, target);
    }

    public void onApply(Entity source, Entity target){}

    public Effects getType(){ return this.effectType; }

    public int getDuration(){return this.duration;}

    public boolean isStackable(){ return stackable; }
}
