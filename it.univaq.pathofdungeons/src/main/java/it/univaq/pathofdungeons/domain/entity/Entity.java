package it.univaq.pathofdungeons.domain.entity;

import java.util.LinkedList;

import it.univaq.pathofdungeons.game.EntityService;
import it.univaq.pathofdungeons.game.Effect;

public abstract class Entity {
    protected String name;

    protected int health;
    protected int healthRegen;
    protected int mana;
    protected int manaRegen;
    protected int physAttack;
    protected int magicAttack;
    protected int critChance;
    protected int spellCritChance;
    protected int physDefence;
    protected int magicDefence;
    protected int speed;
    protected int moveDistance;
    
    protected LinkedList<Effect> onHitEffects = new LinkedList<>();
    protected LinkedList<Effect> turnEndEffects = new LinkedList<>();

    protected EntityService characterService;

    public Entity(String name, int health, int healthRegen, int mana, int manaRegen, int physAttack, int magicAttack, int critChance, int spellCritChance, int physDefence, int magicDefence, int speed, int moveDistance, EntityService characterService){
        this.name = name;
        this.health = health;
        this.healthRegen = healthRegen;
        this.mana = mana;
        this.manaRegen = manaRegen;
        this.physAttack = physAttack;
        this.magicAttack = magicAttack;
        this.critChance = critChance;
        this.spellCritChance = spellCritChance;
        this.physDefence = physDefence;
        this.magicDefence = magicDefence;
        this.speed = speed;
        this.moveDistance = moveDistance;
        this.characterService = characterService;
    }

    public String getName() { return name; }

    public int getHealth() { return health; }

    public void updateHealth(int amount) { this.health = Math.max(this.health - amount, 0); }

    public int getHealthRegen() { return healthRegen; }

    public void setHealthRegen(int healthRegen) { this.healthRegen = healthRegen; }

    public int getMana() { return mana; }

    public void setMana(int mana) { this.mana = mana; }

    public int getManaRegen() { return manaRegen; }

    public void setManaRegen(int manaRegen) { this.manaRegen = manaRegen; }

    public int getPhysAttack() { return physAttack; }

    public void setPhysAttack(int physAttack) { this.physAttack = physAttack; }

    public int getMagicAttack() { return magicAttack; }

    public void setMagicAttack(int magicAttack) { this.magicAttack = magicAttack; }

    public int getCritChance() { return critChance; }

    public void setCritChance(int critChance) { this.critChance = critChance; }

    public int getSpellCritChance() { return spellCritChance; }

    public void setSpellCritChance(int spellCritChance) { this.spellCritChance = spellCritChance; }

    public int getPhysDefence() { return physDefence; }

    public void setPhysDefence(int physDefence) { this.physDefence = physDefence; }

    public int getMagicDefence() { return magicDefence; }

    public void setMagicDefence(int magicDefence) { this.magicDefence = magicDefence; }

    public int getSpeed() { return speed; }

    public void setSpeed(int speed) { this.speed = speed; }

    public int getMoveDistance() { return moveDistance; }

    public void setMoveDistance(int moveDistance) { this.moveDistance = moveDistance; }

    public LinkedList<Effect> getOnHitEffects() { return new LinkedList<>(onHitEffects); }

    public void addOnHitEffect(Effect effect) { onHitEffects.add(effect); }

    public void removeOnHitEffect(Effect effect) { onHitEffects.remove(effect); }

    public LinkedList<Effect> getTurnEndEffects() { return new LinkedList<>(turnEndEffects); }

    public void addTurnEndEffect(Effect effect) { turnEndEffects.add(effect); }

    public void removeTurnEndEffect(Effect effect) { turnEndEffects.remove(effect); }

    public EntityService getCharacterService() { return characterService; }
}
