package it.univaq.pathofdungeons.game.impl;

import java.util.ArrayList;
import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.DungeonDirections;
import it.univaq.pathofdungeons.domain.Room;
import it.univaq.pathofdungeons.domain.StartingRoom;

public class DungeonServiceImpl {

    public Room populateDungeon(int size){
        Room startingRoom = new StartingRoom();
        //TODO: copy rooms into a grid to check room adjacency after generation
        ArrayList<ArrayList<Room>> grid = new ArrayList<>();
        Room currentRoom = startingRoom;
        ArrayList<Room> currentColumn;
        int numRooms = 1;

        currentColumn = new ArrayList<>();
        grid.add(currentColumn);
        grid.getFirst().add(startingRoom);
        //Used for traversing dungeon rooms breadth-first
        LinkedList<Room> toCheck = new LinkedList<>();
        toCheck.add(currentRoom);

        while(numRooms < size || toCheck.size() > 0){
            ArrayList<Room> adjacent = currentRoom.getAdjacent();
            for(DungeonDirections d: DungeonDirections.values()){
                if(adjacent.get(d.index()) == null){
                    Room tempRoom = generateRoom();
                    if(tempRoom != null){
                        currentRoom.setRoom(d, tempRoom);
                        toCheck.add(tempRoom);
                    }
                }
                // Add a connection to the adjacent room if it doesn't already exist
                else if(currentRoom.getRoom(d).getRoom(DungeonDirections.fromIndex(d.getOpposite()))!= currentRoom){
                    currentRoom.getRoom(d).setRoom(DungeonDirections.fromIndex(d.getOpposite()), currentRoom);
                }
            }
            currentRoom = toCheck.removeFirst();
        }
        return startingRoom;
    }

    private Room generateRoom(){


        return null;
    }

}
