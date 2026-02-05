package it.univaq.pathofdungeons.domain.items;

import java.io.Serializable;

public class ItemSlot implements Slot, Serializable{
    private Item item;

    public ItemSlot(){}
    @Override
    public Item getItem(){ return this.item; }
    @Override
    public void setItem(Item item){ this.item = item; }
    @Override
    public boolean isItemValid(Item item){ return true; }
}
