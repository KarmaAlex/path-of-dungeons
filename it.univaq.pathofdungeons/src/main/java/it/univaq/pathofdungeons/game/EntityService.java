package it.univaq.pathofdungeons.game;

import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.spells.Spell;

public interface EntityService {
    void attack(Entity source, Entity target);
    void spell(Spell spell, Entity source, Entity target);
    void special(Entity source, Entity target);
    void updateHealth(Entity source, int amount);
    void onDeath(Entity source);
}
