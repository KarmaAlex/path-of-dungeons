package it.univaq.pathofdungeons.game;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.items.Item;
import it.univaq.pathofdungeons.domain.spells.Spell;

public interface BattleService {
    void attack(Entity target);
    void defend();
    void special(Entity target);
    void item(Item item);
    void spell(Entity target, Spell spell);
    void turnStart();
    void turnEnd();
    int diceRoll(int faces);
}
