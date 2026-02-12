package it.univaq.pathofdungeons.domain.dungeon.rooms;

public class BasicRoom extends Room{
    public BasicRoom(){
        super(RoomTypes.BASIC);
    }

    @Override
    public void onEnter(){
        this.setExplored(true);
    }
}
