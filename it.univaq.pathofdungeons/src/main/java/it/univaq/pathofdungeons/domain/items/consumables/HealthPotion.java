package it.univaq.pathofdungeons.domain.items.consumables;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.EntityStats;
import it.univaq.pathofdungeons.domain.items.ConsumableType;

public class HealthPotion extends Potion{
    private static final String HEALTH_POTION_NAME = "Health potion";
    private static final int HEALTH_POTION_STACK = 20;
    private static final int HEAL_AMOUNT = 100;

    public HealthPotion(int amount) {
        super(amount, HEALTH_POTION_STACK, HEALTH_POTION_NAME, ConsumableType.HEALTH_POTION);
    }

    @Override
    public void useItem(Entity target){
        System.out.println("updating health");
        target.updateStat(EntityStats.HEALTH, HEAL_AMOUNT);
    }

}
