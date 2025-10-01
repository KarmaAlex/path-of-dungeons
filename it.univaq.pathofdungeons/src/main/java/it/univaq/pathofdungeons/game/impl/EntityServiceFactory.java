package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.entity.Enemy;
import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.Player;
import it.univaq.pathofdungeons.game.EntityService;

public class EntityServiceFactory {
    public static <T extends Entity> EntityService getService(Class<T> entityClass){
        if(entityClass == Player.class){
            return new PlayerServiceImpl();
        }
        else if(entityClass == Enemy.class){
            return new EnemyServiceImpl();
        }
        else return null;
    }
}
