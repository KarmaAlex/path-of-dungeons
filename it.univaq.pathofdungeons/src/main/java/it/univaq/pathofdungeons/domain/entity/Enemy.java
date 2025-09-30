package it.univaq.pathofdungeons.domain.entity;

import it.univaq.pathofdungeons.game.EntityService;

public class Enemy extends Entity {

    public Enemy(String name, EntityService characterService){
        super(name, characterService);
    }

}
