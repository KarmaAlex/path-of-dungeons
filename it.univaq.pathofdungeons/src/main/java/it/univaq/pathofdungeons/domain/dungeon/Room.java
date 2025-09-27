package it.univaq.pathofdungeons.domain.dungeon;

import java.util.ArrayList;
import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.Item;

public class Room {
    protected ArrayList<Room> adjacent;
    protected LinkedList<Item> items;

    //TODO: Remove, testing only
    public String icon = "R";

    public Room(){
        items = new LinkedList<>();
        adjacent = new ArrayList<>(DungeonDirections.values().length);
        for(DungeonDirections d: DungeonDirections.values()){
            adjacent.add(null);
        }
    }

    public Room getRoom(DungeonDirections index){ return this.adjacent.get(index.index()); }

    /**
     * Returns a copy of the arraylist that represents adjacent rooms,
     * it should be noted that because it is a copy any changes will require another call
     * to this method to be visible
     * @return A copy of the ArrayList that contains adjacent rooms
     */
    public ArrayList<Room> getAdjacent(){ return new ArrayList<>(adjacent); }

    public void setRoom(DungeonDirections index, Room room){ this.adjacent.set(index.index(), room); }

    public void onInteract(){};
}
