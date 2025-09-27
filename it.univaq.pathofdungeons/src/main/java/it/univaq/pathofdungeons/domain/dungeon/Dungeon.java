package it.univaq.pathofdungeons.domain.dungeon;

public class Dungeon {
    private Room startingRoom;
    private DungeonGrid grid;

    public Dungeon(Room sr, DungeonGrid dg){
        this.startingRoom = sr;
        this.grid = dg;
    }

    public Room getStartingRoom(){ return this.startingRoom; }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        String[][] out = new String[grid.getWidth() * 2][grid.getHeight() * 2];

        for(int i = 0; i < out.length; i += 2){
            for(int j = 0; j < out[i].length; j += 2){
                Room currentRoom = grid.get(new DungeonCoords(i/2, j/2));
                if(currentRoom != null){
                    out[i][j] = currentRoom.icon;
                    for(DungeonDirections d: DungeonDirections.values()){
                        if(currentRoom.getRoom(d) != null){
                            out[i + d.offsetX()][j + d.offsetY()] = "-";
                        }
                        else{
                            try{
                                if(out[i + d.offsetX()][j + d.offsetY()] == null) out[i + d.offsetX()][j + d.offsetY()] = " ";
                            } catch(IndexOutOfBoundsException e){
                                continue;
                            }
                        }
                    }
                }
                else {
                    out[i][j] = " ";
                    for(DungeonDirections d: DungeonDirections.values()){
                        try{
                            if(out[i + d.offsetX()][j + d.offsetY()] == null) out[i + d.offsetX()][j + d.offsetY()] = " ";
                        } catch(IndexOutOfBoundsException e){
                            continue;
                        }
                    }
                }
            }
        }

        for(int i = 1; i < out.length; i += 2){
            for(int j = 0; j < out[i].length; j++){
                if(out[i][j] == null) out[i][j] = " ";
            }
        }

        for(int i = 0; i < out.length; i++){
            for(int j = 0; j < out[i].length; j++){
                sb.append(out[i][j]);
            }
            sb.append("\n");
        }

        return sb.toString();
    }
}
