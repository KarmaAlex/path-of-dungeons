package it.univaq.pathofdungeons.domain.items;

public interface Slot {
    public Item getItem();
    public void setItem(Item item);
    public boolean isItemValid(Item item);
}
