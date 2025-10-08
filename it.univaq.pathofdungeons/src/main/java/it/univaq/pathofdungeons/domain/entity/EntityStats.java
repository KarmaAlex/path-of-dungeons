package it.univaq.pathofdungeons.domain.entity;

public enum EntityStats {
    MAXHEALTH,
    HEALTH,
    HEALTHREGEN,
    MAXMANA,
    MANA,
    MANAREGEN,
    PHYSATTACK,
    MAGICATTACK,
    CRITCHANCE,
    SPELLCRITCHANCE,
    PHYSDEFENCE,
    MAGICDEFENCE,
    SPEED;

    @Override
    public String toString(){
        return this.name().toLowerCase();
    }
}
