package it.univaq.pathofdungeons.domain.dungeon;

import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.entity.player.Player;

public class BasicRoom extends Room{
    public BasicRoom(){
        super(RoomTypes.BASIC);
    }

    @Override
    public void onEnter(LinkedList<Player> players) {
        this.setExplored(true);
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'onEnter'");
    }

    @Override
    public void onInteract(LinkedList<Player> players) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'onInteract'");
    }
}
