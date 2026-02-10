package it.univaq.pathofdungeons.domain.items;

import it.univaq.pathofdungeons.domain.entity.Entity;

public abstract class Consumable extends Item{
    private ConsumableType type;
    

    public Consumable(int amount, int maxStack, String name, ConsumableType type){
        super(amount, maxStack, name);
        this.type = type;
    }

    public abstract void useItem(Entity target);
    
    @Override
    public boolean equals(Object o){
        if(!(o instanceof Consumable)) return false;
        Consumable o1 = (Consumable) o;
        if(o1.type.equals(this.type)) return true;
        return false;
    }

    @Override
    public String toString(){
        return String.format("%s %d/%d", this.getName(), this.getAmount(), this.getMaxStack());
    }
}
