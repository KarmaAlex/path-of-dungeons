package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.game.EntityService;

public class EnemyServiceImpl implements EntityService {

    public void attack(Entity source, Entity target){}

    public void move(Entity source){}

    public void updateHealth(Entity source, int amount){
        source.updateHealth(amount);
        if(source.getHealth() < 1) this.onDeath(source);
    }

    public void spell(Entity source, Entity target){}

    public void onDeath(Entity source){}

}
