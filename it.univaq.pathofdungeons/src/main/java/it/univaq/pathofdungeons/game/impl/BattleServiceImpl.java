package it.univaq.pathofdungeons.game.impl;

import java.util.Random;

import it.univaq.pathofdungeons.domain.Battle;
import it.univaq.pathofdungeons.domain.effects.Effect;
import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.items.Item;
import it.univaq.pathofdungeons.domain.spells.Spell;
import it.univaq.pathofdungeons.game.BattleService;

public class BattleServiceImpl implements BattleService {
    Battle battle;

    public BattleServiceImpl(Battle battle){ this.battle = battle; }

    @Override
    public void attack(Entity source, Entity target){
        // TODO: implement
    }

    @Override
    public void defend(Entity source) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'defend'");
    }

    @Override
    public void special(Entity source, Entity target) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'special'");
    }

    @Override
    public void item(Entity source, Item item) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'item'");
    }

    @Override
    public void spell(Entity source, Entity target, Spell spell) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'spell'");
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

}
