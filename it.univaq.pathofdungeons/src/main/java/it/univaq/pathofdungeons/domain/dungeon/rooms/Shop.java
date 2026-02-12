package it.univaq.pathofdungeons.domain.dungeon.rooms;

public class Shop extends Room{

    public Shop() {
        super(RoomTypes.SHOP);
    }

    @Override
    public void onEnter(){
        this.setExplored(true);
    }

}
