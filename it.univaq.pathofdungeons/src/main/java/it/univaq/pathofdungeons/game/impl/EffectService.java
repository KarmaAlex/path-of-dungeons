package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.effects.Effect;
import it.univaq.pathofdungeons.domain.effects.Effects;
import it.univaq.pathofdungeons.domain.entity.Entity;


public class EffectService {

    private EffectService(){};

    /**
     * Resolves all effects that should be applied at the start of the turn
     * @param turnHolder entity the effects should be resolved on
     */
    public static void onTurnStart(Entity turnHolder) {
        for(Effects e: turnHolder.getEffects().keySet()){
            turnHolder.getEffects().get(e).getEffect().onTurnStart(turnHolder);
        }
    }

    /**
     * Resolves all effects that should be applied at the end of the turn
     * @param turnHolder entity the effects should be resolved on
     */
    public static void onTurnEnd(Entity turnHolder) {
        for(Effects e: turnHolder.getEffects().keySet()){
            turnHolder.getEffects().get(e).getEffect().onTurnEnd(turnHolder);
        }
    }

    //TODO: may or may not be needed, remember to remove if unused
    public static void applyEffect(Effect e, Entity source, Entity target) {
        
    }

    /**
     * Applies an effect to a given entity
     * @param e effect to be applied
     * @param target target of the effect
     */
    public static void applyEffect(Effect e, Entity target) {
        if(target.getEffects().containsKey(e.getType()) && e.isStackable()){
            target.getEffects().get(e.getType()).incrStacks();
            target.getEffects().get(e.getType()).incrDuration(e.getDuration());
        }
        else{
            target.addEffect(e);
        }
    }
    
    /**
     * Removes an effect from the target's list of active effects
     * @param e effect to be removed
     * @param target entity to remove the effect from
     */
    public static void removeEffect(Effect e, Entity target){
        target.getEffects().remove(e.getType());
    }

    //TODO: may or may not be needed, remember to remove if unused
    public static void removeEffect(Effect e, Entity target, Entity source) {
        
    }
}
