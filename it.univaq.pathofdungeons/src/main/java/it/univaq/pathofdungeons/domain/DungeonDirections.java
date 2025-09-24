package it.univaq.pathofdungeons.domain;

public enum DungeonDirections {
    LEFT(0),
    RIGHT(1),
    UP(2),
    DOWN(3);

    private final int index;

    private DungeonDirections(int index){
        this.index = index;
    }

    public int index(){ return this.index; }
    public static DungeonDirections fromIndex(int index){
        for(DungeonDirections d: DungeonDirections.values()){ if(d.index == index) return d;}
        return null;
    }
    // This assumes opposing directions are next to eachother
    public int getOpposite(){ return this.index % 2 == 0 ? this.index + 1: this.index - 1; }
}