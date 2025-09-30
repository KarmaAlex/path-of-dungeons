package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.EntityStats;
import it.univaq.pathofdungeons.game.EntityService;

public class PlayerServiceImpl implements EntityService{
    public void attack(Entity source, Entity target){}

    public void move(Entity source){}

    public void updateHealth(Entity source, int amount){
        source.updateStat(EntityStats.HEALTH, amount);
    }

    public void spell(Entity source, Entity target){}

    public void onDeath(Entity source){}
}
