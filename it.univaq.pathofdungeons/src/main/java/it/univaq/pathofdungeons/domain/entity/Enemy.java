package it.univaq.pathofdungeons.domain.entity;

import it.univaq.pathofdungeons.game.EntityService;

public class Enemy extends Entity {

    public Enemy(String name, int health, int healthRegen, int mana, int manaRegen, int physAttack, int magicAttack, int critChance, int spellCritChance, int physDefence, int magicDefence, int speed, int moveDistance, EntityService characterService){
        super(name, health, healthRegen, mana, manaRegen, physAttack, magicAttack, critChance, spellCritChance, physDefence, magicDefence, speed, moveDistance, characterService);
    }

}
