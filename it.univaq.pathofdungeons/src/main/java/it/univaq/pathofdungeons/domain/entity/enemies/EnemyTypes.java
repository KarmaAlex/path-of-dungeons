package it.univaq.pathofdungeons.domain.entity.enemies;

public enum EnemyTypes {
    ZOMBIE,
    SKELETON,
    SPIDER,
    SLIME,
    MAGMASLIME,
    GOLEM;

    @Override
    public String toString(){
        return this.name().substring(0, 1).toUpperCase() + this.name().substring(1).toLowerCase();
    }

    public static EnemyTypes fromString(String s){
        for(EnemyTypes c: EnemyTypes.values()){ if(s.equals(c.toString())) return c;}
        return null;
    }
}
