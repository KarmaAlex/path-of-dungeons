package it.univaq.pathofdungeons.domain.dungeon.rooms;

public class NPCRoom extends Room{

    public NPCRoom(){
        super(RoomTypes.NPC);
    }

    @Override
    public void onEnter(){
        this.setExplored(true);
    }

}
