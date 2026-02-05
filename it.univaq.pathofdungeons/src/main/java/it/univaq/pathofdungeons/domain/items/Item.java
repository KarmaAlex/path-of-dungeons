package it.univaq.pathofdungeons.domain.items;

import java.io.Serializable;

public abstract class Item implements Serializable{
    private boolean equippable = false;
    private int amount;
    private int maxStack;
    private String name;

    public Item(int amount, int itemStack, String name){
        this.amount = amount;
        this.maxStack = itemStack;
        this.name = name;
    }

    public boolean addStack(int amount){
        if(this.amount + amount > maxStack) return false;
        this.amount += amount;
        return true;
    }

    public int getAmount(){ return this.amount; }
    public int getMaxStack(){ return this.maxStack; }

    protected void setEquippable(boolean val){ this.equippable = val; }
    public boolean getEquippable(){ return this.equippable; }

    public String getName(){ return this.name; }
}
