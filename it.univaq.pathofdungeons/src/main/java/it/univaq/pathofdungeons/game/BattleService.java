package it.univaq.pathofdungeons.game;

import it.univaq.pathofdungeons.domain.Battle;
import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.items.Item;
import it.univaq.pathofdungeons.domain.spells.Spell;

public interface BattleService {
    void attack(Entity target) throws MissingTargetException;
    void defend();
    void special(Entity target) throws MissingTargetException;
    void item(Item item);
    void spell(Entity target, Spell spell) throws MissingTargetException, MissingManaException;
    boolean turnStart();
    void turnEnd();
    int diceRoll(int faces);
    Battle getBattle();
    Entity getTurnHolder();
}
