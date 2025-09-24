package it.univaq.pathofdungeons.game.impl;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.Stack;

import it.univaq.pathofdungeons.domain.DungeonDirections;
import it.univaq.pathofdungeons.domain.Room;
import it.univaq.pathofdungeons.domain.StartingRoom;

public class DungeonServiceImpl {

    public Room populateDungeon(int size){
        Room startingRoom = new StartingRoom();
        ArrayList<ArrayList<Room>> grid = new ArrayList<>();
        Room currentRoom = startingRoom;
        int numRooms = 1;

        grid.add(new ArrayList<>());
        grid.getFirst().add(startingRoom);
        //TODO: decide if breadth-first or depth-first is better (likely the second)
        Stack<Room> toCheck = new Stack<>();
        toCheck.push(currentRoom);

        while(numRooms < size || toCheck.size() > 0){
            ArrayList<Room> adjacent = currentRoom.getAdjacent();
            for(DungeonDirections d: DungeonDirections.values()){
                if(adjacent.get(d.index()) == null){
                    Room tempRoom = generateRoom();
                    if(tempRoom != null){
                        switch(d){
                            case LEFT:
                                break;
                            case RIGHT:
                                break;
                            case UP:
                                break;
                            case DOWN:
                                break;
                        }
                    }
                }
            }
            currentRoom = toCheck.pop();
        }


        return startingRoom;
    }

    private Room generateRoom(){


        return null;
    }

}
