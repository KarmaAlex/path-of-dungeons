package it.univaq.pathofdungeons.game.impl;

import it.univaq.pathofdungeons.domain.dungeon.Dungeon;
import it.univaq.pathofdungeons.domain.dungeon.DungeonCoords;
import it.univaq.pathofdungeons.domain.dungeon.DungeonDirections;
import it.univaq.pathofdungeons.domain.dungeon.DungeonGrid;
import it.univaq.pathofdungeons.domain.dungeon.Room;
import it.univaq.pathofdungeons.domain.dungeon.RoomTypes;
import it.univaq.pathofdungeons.game.DungeonService;

public class DungeonServiceImpl implements DungeonService{
    Dungeon dungeon;

    public void setDungeon(Dungeon dungeon){
        this.dungeon = dungeon;
    }

    @Override
    public RoomTypes[][] getRoomGrid(int size){
        RoomTypes[][] out = new RoomTypes[size][size];
        DungeonGrid grid = dungeon.getGrid();
        DungeonCoords currentCoords = grid.find(dungeon.getCurrentRoom());
        int x = Math.max(currentCoords.getX() - size / 4, 0);
        int yBase = Math.max(currentCoords.getY() - size / 4, 0);
        int y = 0;

        for(int i = 1; i < out.length; i+=2){
            y = yBase;
            for(int j = 1; j < out[i].length; j+=2){
                Room room = grid.get(new DungeonCoords(x, y));
                if(room != null){
                    out[i][j] = room.getRoomType();
                    for(DungeonDirections d: DungeonDirections.values()){
                        try{
                            RoomTypes type;
                            if(d == DungeonDirections.LEFT || d == DungeonDirections.RIGHT) type = RoomTypes.CORRIDORH;
                            else type = RoomTypes.CORRIDORV;
                            if(room.getRoom(d) != null){ out[i + d.offsetX()][j + d.offsetY()] = type; }
                            else out[i + d.offsetX()][j + d.offsetY()] = RoomTypes.NONE;
                        } catch(IndexOutOfBoundsException e){ continue; }
                    }
                }
                y++;
            }
            x++;
        }
        return out;
    }

    @Override
    public void movePlayers(DungeonDirections dir){
        Room currentRoom = dungeon.getCurrentRoom();
        if(currentRoom.getRoom(dir) != null){
            dungeon.setCurrentRoom(currentRoom.getRoom(dir));
        }
    }

    @Override
    public void interact(Room currentRoom){
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'interact'");
    }
}
