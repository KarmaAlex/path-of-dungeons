package it.univaq.pathofdungeons.game.impl;

import java.util.Random;

import it.univaq.pathofdungeons.domain.Battle;
import it.univaq.pathofdungeons.domain.BattleActions;
import it.univaq.pathofdungeons.domain.effects.Effect;
import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.game.BattleService;

public class BattleServiceImpl implements BattleService {
    Battle battle;

    public BattleServiceImpl(Battle battle){ this.battle = battle; }

    @Override
    public void attack(Entity source, Entity target){
        // TODO: implement
    }

    @Override
    public void turnStart(Entity source){
        for(Effect e: source.getEffects()){
            e.onTurnStart(source);
        }
    }

    @Override
    public void turnEnd(Entity source){
        for(Effect e: source.getEffects()){
            e.onTurnEnd(source);
        }
    }

    @Override
    public int diceRoll(int faces){
        return new Random().nextInt(faces);
    }

    @Override
    public void action(Entity source, BattleActions action, Entity target){
        switch(action){
            case ATTACK:
                break;
            case DEFEND:
                break;
            case SPECIAL:
                break;
            case SPELL:
                break;
        }
        //TODO: implement
    }

}
