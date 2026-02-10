package it.univaq.pathofdungeons.domain.items;

import java.io.Serializable;

public class ItemSlot implements Slot, Serializable{
    private Consumable item;

    public ItemSlot(){}
    @Override
    public Consumable getItem(){ return this.item; }
    @Override
    public void setItem(Item item){ this.item = (Consumable)item; }
    @Override
    public boolean isItemValid(Item item){ return true; }
}
