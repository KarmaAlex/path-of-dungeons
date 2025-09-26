package it.univaq.pathofdungeons.game;

import it.univaq.pathofdungeons.domain.dungeon.Room;

public interface DungeonService {
    Room populateDungeon();
    Room generateRoom();
}
