package it.univaq.pathofdungeons.controller;

import javafx.scene.control.Label;

public class PlayerStatus {
    Label nameLabel;
    Label healthLabel;
    int health;
    int maxHealth;
    Label manaLabel;
    int mana;
    int maxMana;

    public PlayerStatus(Label nameL, Label healthL, Label manaL, String name, int health, int maxHealth, int mana, int maxMana){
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
    }

    public void setHealth(int health){ this.health = health; updateHealth(); }
    public void setMaxHealth(int maxHealth){ this.maxHealth = maxHealth; updateHealth(); }
    public void setMana(int mana){ this.mana = mana; updateMana(); }
    public void setMaxMana(int maxMana){ this.maxMana = maxMana; updateMana(); }
    public void setName(String name){ this.nameLabel.setText(name); }

    private void updateHealth(){ this.healthLabel.setText(String.format("%d/%d", health, maxHealth)); }
    private void updateMana(){ this.manaLabel.setText(String.format("%d/%d", mana, maxMana)); }
}
