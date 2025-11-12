package it.univaq.pathofdungeons.game.impl;

import java.io.IOException;
import java.io.InputStream;
import java.util.HashMap;
import java.util.LinkedList;

import com.alibaba.fastjson2.JSON;

import it.univaq.pathofdungeons.domain.Loadout;
import it.univaq.pathofdungeons.domain.entity.EntityInventory;
import it.univaq.pathofdungeons.domain.entity.player.PlayerClasses;
import it.univaq.pathofdungeons.domain.items.EquipSlots;
import it.univaq.pathofdungeons.domain.items.equippable.BaseItem;
import it.univaq.pathofdungeons.domain.items.equippable.Equippable;

public class EquippableFactory {
    private static final String LOADOUTS_BASE = "config/loadouts/";
    private static final String LOADOUTS_EXT = ".json";
    private static final String BASES_BASE = "config/item_bases/";
    private static final String[] BASES_PATHS = new String[] {"belts", "boots", "chestpieces", "gloves", "helmets", "rings"};
    private static final HashMap<EquipSlots, LinkedList<BaseItem>> basesMap;

    static {
        basesMap = new HashMap<>();
        try{
            for(int i = 0; i < BASES_PATHS.length; i++){
                InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(BASES_BASE + BASES_PATHS[i] + LOADOUTS_EXT);
                LinkedList<BaseItem> bases = new LinkedList<>(JSON.parseArray(is.readAllBytes(), BaseItem.class));
                // Assuming all items in the same file have the same slot
                basesMap.put(bases.getFirst().getSlot(), bases);
            }
            
        } catch(IOException e){
            e.printStackTrace();
        }
        //Load item configuration into static variables to avoid IO calls every time we create an item
    }

    public EquippableFactory(){}

    //TODO implement
    public static Equippable getRandomItem(){ return null; }

    public static EntityInventory getPlayerLoadout(PlayerClasses pclass){
        // Reminder that JSON.parseObject will call constructors with default values if an entry is present but no value is assigned
        try(InputStream is = Thread.currentThread().getContextClassLoader().getResourceAsStream(LOADOUTS_BASE + pclass.toString().toLowerCase() + LOADOUTS_EXT)){
            Loadout loadout = JSON.parseObject(is.readAllBytes(), Loadout.class);
            return new EntityInventory(loadout);
        } catch(IOException e){
            e.printStackTrace();
        }
        return null;
    }
}
