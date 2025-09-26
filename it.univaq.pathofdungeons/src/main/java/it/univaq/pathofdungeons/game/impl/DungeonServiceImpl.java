package it.univaq.pathofdungeons.game.impl;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Random;

import it.univaq.pathofdungeons.domain.dungeon.Dungeon;
import it.univaq.pathofdungeons.domain.dungeon.DungeonCoords;
import it.univaq.pathofdungeons.domain.dungeon.DungeonDirections;
import it.univaq.pathofdungeons.domain.dungeon.DungeonGrid;
import it.univaq.pathofdungeons.domain.dungeon.Room;
import it.univaq.pathofdungeons.domain.dungeon.StartingRoom;

public class DungeonServiceImpl {

    private static final int DOOR_GEN_CHANCE_PERC = 50;
    private static final int ROOM_GEN_CHANCE_PERC = 30;

    public Dungeon populateDungeon(int size){
        Room startingRoom = new StartingRoom();
        //TODO: copy rooms into a grid to check room adjacency after generation
        DungeonGrid grid = new DungeonGrid();
        Room currentRoom = startingRoom;
        int numRooms = 1;
        Random rand = new Random();

        grid.add(new DungeonCoords(0, 0), currentRoom);
        //Used for traversing dungeon rooms breadth-first
        LinkedList<Room> toCheck = new LinkedList<>();
        toCheck.add(currentRoom);

        while(numRooms < size || toCheck.size() > 0){
            ArrayList<Room> adjacent = currentRoom.getAdjacent();
            for(DungeonDirections d: DungeonDirections.values()){
                if(adjacent.get(d.index()) == null){
                    Room adj = grid.getAdj(d, currentRoom);
                    if(adj == null){
                        Room tempRoom = generateRoom();
                        if(tempRoom != null){
                            currentRoom.setRoom(d, tempRoom);
                            toCheck.add(tempRoom);
                            grid.add(d, tempRoom, currentRoom);
                        }
                    }
                    else if(rand.nextInt(100) < DOOR_GEN_CHANCE_PERC) {
                        currentRoom.setRoom(d, adj);
                        adj.setRoom(DungeonDirections.fromIndex(d.getOpposite()), currentRoom);
                    }
                }
                // Add a connection to the adjacent room if it doesn't already exist with a 50% chance
                else if(currentRoom.getRoom(d).getRoom(DungeonDirections.fromIndex(d.getOpposite())) != currentRoom){
                    if(rand.nextInt(100) < DOOR_GEN_CHANCE_PERC) currentRoom.getRoom(d).setRoom(DungeonDirections.fromIndex(d.getOpposite()), currentRoom);
                }
            }
            currentRoom = toCheck.removeFirst();
        }
        //TODO: Make the last added room the boss room
        return new Dungeon(startingRoom, grid);
    }

    private Room generateRoom(){
        //TODO: Implement this
        Random rand = new Random();
        if(rand.nextInt(100) < ROOM_GEN_CHANCE_PERC) return new Room();
        return null;
    }

}
