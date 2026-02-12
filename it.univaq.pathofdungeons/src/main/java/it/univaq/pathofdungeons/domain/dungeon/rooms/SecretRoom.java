package it.univaq.pathofdungeons.domain.dungeon.rooms;

public class SecretRoom extends Room{

    public SecretRoom(){
        super(RoomTypes.SECRET);
        
    }

    @Override
    public void onEnter(){
        this.setExplored(true);
    }

}
