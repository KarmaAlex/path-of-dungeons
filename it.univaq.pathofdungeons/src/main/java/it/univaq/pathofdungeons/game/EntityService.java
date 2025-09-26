package it.univaq.pathofdungeons.game;

import it.univaq.pathofdungeons.domain.entity.Entity;

public interface EntityService {
    void attack(Entity source, Entity target);
    void move(Entity source);
    void spell(Entity source, Entity target);
    void updateHealth(Entity source, int amount);
    void onDeath(Entity source);
}
