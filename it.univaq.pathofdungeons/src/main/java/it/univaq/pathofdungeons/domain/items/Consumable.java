package it.univaq.pathofdungeons.domain.items;

public class Consumable extends Item{
    private ConsumableType type;
    

    public Consumable(int amount, int maxStack, String name){
        super(amount, maxStack, name);
    }

    @Override
    public boolean equals(Object o){
        if(!(o instanceof Consumable)) return false;
        Consumable o1 = (Consumable) o;
        if(o1.type.equals(this.type)) return true;
        return false;
    }
}
