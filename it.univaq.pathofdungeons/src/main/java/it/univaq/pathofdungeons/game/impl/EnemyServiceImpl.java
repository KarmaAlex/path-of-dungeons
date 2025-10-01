package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.EntityStats;
import it.univaq.pathofdungeons.domain.spells.Spell;
import it.univaq.pathofdungeons.game.EntityService;

public class EnemyServiceImpl implements EntityService {

    public void attack(Entity source, Entity target){}

    public void move(Entity source){}

    public void updateHealth(Entity source, int amount){
        source.updateStat(EntityStats.HEALTH, amount);
        if(source.getStat(EntityStats.HEALTH) < 1) this.onDeath(source);
    }

    public void spell(Spell spell, Entity source, Entity target){}

    public void onDeath(Entity source){}

    public void special(Entity source, Entity target){};
}
