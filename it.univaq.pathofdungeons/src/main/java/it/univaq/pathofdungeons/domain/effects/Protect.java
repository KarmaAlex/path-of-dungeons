package it.univaq.pathofdungeons.domain.effects;

import it.univaq.pathofdungeons.domain.entity.Entity;

public class Protect extends Effect{
    private Entity protector;

    public Protect() {
        super(Effects.PROTECT, false);
    }

    @Override
    public void onApply(Entity source, Entity target){
        this.protector = source;
    }

    @Override
    public int onDamageTaken(Entity target, int damage, boolean physical){
        protector.takeDamage(damage, physical);
        return 0;
    }

}
