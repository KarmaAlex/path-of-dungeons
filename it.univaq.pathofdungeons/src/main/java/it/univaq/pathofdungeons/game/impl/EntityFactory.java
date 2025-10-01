package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.EntityTypes;
import it.univaq.pathofdungeons.domain.entity.Enemy;
import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.Player;
import it.univaq.pathofdungeons.game.EntityService;

public class EntityFactory {
    public static Entity getEntity(EntityTypes entity){
        EntityService service;
        switch(entity){
            case PLAYER:
                service = EntityServiceFactory.getService(Player.class);
                return new Player(service);
            case ZOMBIE:
                service = EntityServiceFactory.getService(Enemy.class);
                return new Enemy(service);
            default:
                return null;
        }
    }
}
