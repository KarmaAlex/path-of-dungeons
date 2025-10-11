package it.univaq.pathofdungeons.game.impl;

import java.util.Collections;
import java.util.LinkedList;
import java.util.Random;

import it.univaq.pathofdungeons.domain.Battle;
import it.univaq.pathofdungeons.domain.effects.Effect;
import it.univaq.pathofdungeons.domain.effects.Effects;
import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.EntityStats;
import it.univaq.pathofdungeons.domain.items.Item;
import it.univaq.pathofdungeons.domain.spells.Spell;
import it.univaq.pathofdungeons.game.BattleService;

public class BattleServiceImpl implements BattleService {
    Battle battle;
    LinkedList<Entity> turnOrder;
    Entity head;
    Entity turnHolder;

    public BattleServiceImpl(Battle battle){ 
        this.battle = battle;
        this.turnOrder = new LinkedList<>(battle.getPlayers());
        this.turnOrder.addAll(battle.getEnemies());
        Collections.sort(turnOrder);
        this.head = turnOrder.getFirst();
        this.turnHolder = head;
    }

    @Override
    public void attack(Entity target){
        float mult = 1;
        if(new Random().nextInt(100) < turnHolder.getStat(EntityStats.CRITCHANCE)) mult = 1.5f;
        target.updateStat(EntityStats.HEALTH, (int)(turnHolder.getStat(EntityStats.PHYSATTACK) * mult) - target.getStat(EntityStats.PHYSDEFENCE));
    }

    @Override
    public void defend(){
        EffectFactory.getEffect(Effects.DEFEND).apply(turnHolder);
    }

    @Override
    public void special(Entity target){
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'special'");
    }

    @Override
    public void item(Item item){
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'item'");
    }

    @Override
    public void spell(Entity target, Spell spell) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'spell'");
    }

    @Override
    public void turnStart(){
        for(Effect e: turnHolder.getEffects()){
            e.onTurnStart(turnHolder);
        }
    }

    @Override
    public void turnEnd(){
        for(Effect e: turnHolder.getEffects()){
            e.onTurnEnd(turnHolder);
        }
        if(turnOrder.getFirst().equals(head)){
            Collections.sort(turnOrder);
            head = turnOrder.getFirst();
            turnHolder = head;
        }
        else{
            turnHolder = turnOrder.removeFirst();
            turnOrder.add(turnHolder);
        }
    }

    @Override
    public int diceRoll(int faces){
        return new Random().nextInt(faces);
    }

}
