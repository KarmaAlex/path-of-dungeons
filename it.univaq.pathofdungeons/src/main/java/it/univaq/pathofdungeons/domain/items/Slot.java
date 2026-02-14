package it.univaq.pathofdungeons.domain.items;

import java.io.Serializable;

public interface Slot extends Serializable{
    public Item getItem();
    public void setItem(Item item);
    public boolean isItemValid(Item item);
}
