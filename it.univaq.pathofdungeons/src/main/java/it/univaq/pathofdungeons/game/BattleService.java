package it.univaq.pathofdungeons.game;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.items.Item;
import it.univaq.pathofdungeons.domain.spells.Spell;

public interface BattleService {
    void attack(Entity source, Entity target);
    void defend(Entity source);
    void special(Entity source, Entity target);
    void item(Entity source, Item item);
    void spell(Entity source, Entity target, Spell spell);
    void turnStart(Entity source);
    void turnEnd(Entity source);
    int diceRoll(int faces);
}
