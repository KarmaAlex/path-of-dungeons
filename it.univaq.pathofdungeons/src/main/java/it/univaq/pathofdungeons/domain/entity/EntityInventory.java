package it.univaq.pathofdungeons.domain.entity;

import java.util.HashMap;

import it.univaq.pathofdungeons.domain.Loadout;
import it.univaq.pathofdungeons.domain.items.EquipSlots;
import it.univaq.pathofdungeons.domain.items.equippable.Equippable;

public class EntityInventory {
    private HashMap<EquipSlots, Equippable> equips;

    public EntityInventory(){
        this.equips = new HashMap<>();
        for(EquipSlots s: EquipSlots.values()){
            equips.put(s, null);
        }
    }

    public EntityInventory(Loadout loadout){
        this();
        for(Equippable e: loadout.getAllSlots()){
            if(e != null) equips.put(e.getSlot(), e);
        }
    }

    public Equippable getItemSlot(EquipSlots s){ return equips.get(s); }

    public Equippable equipItem(EquipSlots s, Equippable e){
        Equippable equipped = equips.get(s);
        equips.put(s, e);
        return equipped;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        for(Equippable e: this.equips.values()){
            if(e != null) sb.append(String.format("[Slot: %s, Item: %s] ", e.getSlot(), e.toString()));
        }
        return sb.toString();
    }
}
