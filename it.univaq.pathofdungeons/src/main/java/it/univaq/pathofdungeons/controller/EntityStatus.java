package it.univaq.pathofdungeons.controller;

import javafx.scene.control.Labeled;

public class EntityStatus {
    Labeled nameLabel;
    Labeled healthLabel;
    int health;
    int maxHealth;
    Labeled manaLabel;
    int mana;
    int maxMana;

    public EntityStatus(Labeled nameL, Labeled healthL, Labeled manaL, String name, int health, int maxHealth, int mana, int maxMana){
        this.nameLabel = nameL;
        this.nameLabel.setVisible(true);
        this.nameLabel.setText(name);
        this.healthLabel = healthL;
        this.healthLabel.setVisible(true);
        this.health = health;
        this.maxHealth = maxHealth;
        this.manaLabel = manaL;
        this.manaLabel.setVisible(true);
        this.mana = mana;
        this.maxMana = maxMana;
        this.updateHealth();
        this.updateMana();
        this.updateSizes();
    }

    public void setHealth(int health){ this.health = health; updateHealth(); }
    public void setMaxHealth(int maxHealth){ this.maxHealth = maxHealth; updateHealth(); }
    public void setMana(int mana){ this.mana = mana; updateMana(); }
    public void setMaxMana(int maxMana){ this.maxMana = maxMana; updateMana(); }
    public void setName(String name){ this.nameLabel.setText(name); updateSizes();}

    private void updateHealth(){ this.healthLabel.setText(String.format("%d/%d", health, maxHealth)); updateSizes();}
    private void updateMana(){ this.manaLabel.setText(String.format("%d/%d", mana, maxMana)); updateSizes();}

    private void updateSizes(){
        //TODO check why this doesn't center the values
        double width = Math.max(Math.max(healthLabel.getPrefWidth(), manaLabel.getPrefWidth()), nameLabel.getPrefWidth());
        this.healthLabel.setMinWidth(width);
        this.manaLabel.setMinWidth(width);
        this.nameLabel.setMinWidth(width);
    }
}
