package it.univaq.pathofdungeons.controller;

import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.Battle;
import it.univaq.pathofdungeons.domain.entity.EntityStats;
import it.univaq.pathofdungeons.domain.entity.enemies.Enemy;
import it.univaq.pathofdungeons.domain.entity.player.Player;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Labeled;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.input.KeyCode;

public class BattleViewController implements DataInitializable<Battle>{
    @FXML
    HBox root;
    @FXML
    HBox playerName;
    @FXML
    HBox playerHealth;
    @FXML
    HBox playerMana;
    @FXML
    VBox enemyName;
    @FXML
    VBox enemyHealth;
    @FXML
    VBox enemyMana;

    Battle battle;
    LinkedList<EntityStatus> playerStatuses;
    LinkedList<EntityStatus> enemyStatuses;

    @Override
    public void initialize(Battle data) {
        this.battle = data;
        playerStatuses = new LinkedList<>();
        enemyStatuses = new LinkedList<>();
        this.updateStatuses();
        root.setOnKeyReleased((event)->{
            switch(event.getCode()){
                case KeyCode.DIGIT1:
                    System.out.println("pressed key 1");
                    break;
                case KeyCode.DIGIT2:
                    System.out.println("pressed key 2");
                    break;
                case KeyCode.DIGIT3:
                    System.out.println("pressed key 3");
                    break;
                case KeyCode.DIGIT4:
                    System.out.println("pressed key 4");
                    break;
                case KeyCode.DIGIT5:
                    System.out.println("pressed key 5");
                    break;
                default:
                    break;
            }
        });
    }

    private void updateStatuses(){
        LinkedList<Player> players = battle.getPlayers();
        if(players.size() < playerStatuses.size() || playerStatuses.size() == 0){
            LinkedList<LinkedList<Node>> playerInfo = new LinkedList<>();
            playerInfo.add(new LinkedList<>(playerName.getChildren()));
            playerInfo.add(new LinkedList<>(playerHealth.getChildren()));
            playerInfo.add(new LinkedList<>(playerMana.getChildren()));
            playerStatuses = new LinkedList<>();
            for(int i = 0; i < players.size(); i++){
                Player player = players.get(i);
                playerStatuses.add(new EntityStatus((Labeled)playerInfo.get(0).get(i), (Labeled)playerInfo.get(1).get(i), (Labeled)playerInfo.get(2).get(i),
                player.getName(), player.getStat(EntityStats.HEALTH), player.getStat(EntityStats.MAXHEALTH),
                player.getStat(EntityStats.MANA), player.getStat(EntityStats.MAXMANA)));
            }
            playerInfo = null;
        }
        else{
            for(int i = 0; i < players.size(); i++){
                playerStatuses.get(i).setHealth(players.get(i).getStat(EntityStats.HEALTH));
                playerStatuses.get(i).setMaxHealth(players.get(i).getStat(EntityStats.MAXHEALTH));
                playerStatuses.get(i).setMana(players.get(i).getStat(EntityStats.MANA));
                playerStatuses.get(i).setMaxMana(players.get(i).getStat(EntityStats.MAXMANA));
            }
        }
        LinkedList<Enemy> enemies = battle.getEnemies();
        if(enemies.size() < enemyStatuses.size() || enemyStatuses.size() == 0){
            LinkedList<LinkedList<Node>> enemyInfo = new LinkedList<>();
            enemyInfo.add(new LinkedList<>(enemyName.getChildren()));
            enemyInfo.add(new LinkedList<>(enemyHealth.getChildren()));
            enemyInfo.add(new LinkedList<>(enemyMana.getChildren()));
            enemyStatuses = new LinkedList<>();
            for(int i = 0; i < enemies.size(); i++){
                Enemy enemy = enemies.get(i);
                enemyStatuses.add(new EntityStatus((Labeled)enemyInfo.get(0).get(i), (Labeled)enemyInfo.get(1).get(i), (Labeled)enemyInfo.get(2).get(i),
                enemy.getName(), enemy.getStat(EntityStats.HEALTH), enemy.getStat(EntityStats.MAXHEALTH), 
                enemy.getStat(EntityStats.MANA), enemy.getStat(EntityStats.MAXMANA)));
            }
            enemyInfo = null;
        }
        else{
            for(int i = 0; i < enemies.size(); i++){
                enemyStatuses.get(i).setHealth(enemies.get(i).getStat(EntityStats.HEALTH));
                enemyStatuses.get(i).setMaxHealth(enemies.get(i).getStat(EntityStats.MAXHEALTH));
                enemyStatuses.get(i).setMana(enemies.get(i).getStat(EntityStats.MANA));
                enemyStatuses.get(i).setMaxMana(enemies.get(i).getStat(EntityStats.MAXMANA));
            }
        }
    }

    @Override
    public void postInitialize(){
        root.requestFocus();
    }
    
}
