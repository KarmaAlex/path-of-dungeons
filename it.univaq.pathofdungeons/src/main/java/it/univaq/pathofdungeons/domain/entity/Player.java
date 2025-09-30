package it.univaq.pathofdungeons.domain.entity;

import it.univaq.pathofdungeons.game.EntityService;

public class Player extends Entity {
    private boolean savingThrow;

    public Player(String name, EntityService characterService){
        super(name, characterService);
        this.savingThrow = true;
    }

    public boolean hasSavingThrow(){ return savingThrow; }

    public void resetSavingThrow(){ savingThrow = true; }
}
