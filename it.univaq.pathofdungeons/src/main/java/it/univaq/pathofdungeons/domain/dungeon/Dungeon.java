package it.univaq.pathofdungeons.domain.dungeon;

public class Dungeon {
    private Room startingRoom;
    private DungeonGrid grid;

    public Dungeon(Room sr, DungeonGrid dg){
        this.startingRoom = sr;
        this.grid = dg;
    }

    @Override
    public String toString(){
        StringBuilder sb = new StringBuilder();
        String[][] out = new String[grid.getWidth()][grid.getHeight()];

        for(int i = 0; i < out.length; i++){
            for(int j = 0; j < out[i].length; j++){
                try{
                    if(grid.get(new DungeonCoords(i, j)) != null) out[i][j] = grid.get(new DungeonCoords(i, j)).icon;
                    else out[i][j] = " ";
                } catch(IndexOutOfBoundsException e){
                    out[i][j] = " ";
                }
            }
        }

        return sb.toString();
    }
}
