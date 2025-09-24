package it.univaq.pathofdungeons.game;

import it.univaq.pathofdungeons.domain.Room;

public interface DungeonService {
    Room populateDungeon();
    Room generateRoom();
}
