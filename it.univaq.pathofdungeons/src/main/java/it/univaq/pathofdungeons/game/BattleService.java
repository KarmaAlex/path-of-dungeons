package it.univaq.pathofdungeons.game;

import it.univaq.pathofdungeons.domain.BattleActions;
import it.univaq.pathofdungeons.domain.entity.Entity;

public interface BattleService {
    void attack(Entity source, Entity target);
    void turnStart(Entity source);
    void turnEnd(Entity source);
    int diceRoll(int faces);
    void action(Entity source, BattleActions action, Entity target);
}
