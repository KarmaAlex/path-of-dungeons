package it.univaq.pathofdungeons.domain;

import java.util.ArrayList;
import java.util.LinkedList;

public class Room {
    protected ArrayList<Room> adjacent;

    protected LinkedList<Item> items;

    public Room(){
        items = new LinkedList<>();
        adjacent = new ArrayList<>(DungeonDirections.values().length);
    }

    public Room getRoom(DungeonDirections index){ return this.adjacent.get(index.index()); }
    /* Returns a copy of the arraylist that represents adjacent rooms 
     * modifications will not be visible from the outside unless called again but that is not a problem 
     */ 
    public ArrayList<Room> getAdjacent(){ return new ArrayList<>(adjacent); }

    public void setRoom(DungeonDirections index, Room room){ this.adjacent.set(index.index(), room); }

    public void onInteract(){};
}
