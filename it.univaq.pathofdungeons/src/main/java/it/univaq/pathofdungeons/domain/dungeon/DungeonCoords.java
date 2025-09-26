package it.univaq.pathofdungeons.domain.dungeon;

/**
 * Class that represents coordinates in the dungeon in the form of a pair of X and Y coordinates
 */
public class DungeonCoords {
    private int x;
    private int y;

    /**
     * Creates a DungeonCoords from the given coordinates
     * @param x Horizontal coordinate
     * @param y Vertical coordinate
     */
    public DungeonCoords(int x, int y){
        this.x = x;
        this.y = y;
    }

    public int getX(){ return this.x; }
    public int getY(){ return this.y; }
    public void setX(int x){ this.x = x; }
    public void setY(int y){ this.y = y; }
}
