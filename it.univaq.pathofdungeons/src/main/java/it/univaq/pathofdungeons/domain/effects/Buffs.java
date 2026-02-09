package it.univaq.pathofdungeons.domain.effects;

import it.univaq.pathofdungeons.utils.StringUtils;

public enum Buffs {
    HASTE,
    REGENERATION,
    DEFEND,
    HEAL;

    @Override
    public String toString(){
        return StringUtils.capitalize(this.name());
    }
}
