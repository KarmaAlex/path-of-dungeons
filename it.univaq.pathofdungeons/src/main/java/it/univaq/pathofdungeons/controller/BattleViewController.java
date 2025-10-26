package it.univaq.pathofdungeons.controller;

import java.util.Arrays;
import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.Battle;
import it.univaq.pathofdungeons.domain.entity.Entity;
import it.univaq.pathofdungeons.domain.entity.EntityStats;
import it.univaq.pathofdungeons.domain.spells.Spell;
import it.univaq.pathofdungeons.game.MissingManaException;
import it.univaq.pathofdungeons.game.MissingTargetException;
import it.univaq.pathofdungeons.view.ViewDispatcher;
import it.univaq.pathofdungeons.view.ViewException;
import javafx.fxml.FXML;
import javafx.scene.Node;
import javafx.scene.control.Button;
import javafx.scene.control.Labeled;
import javafx.scene.control.ScrollPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.text.TextFlow;
import javafx.scene.input.KeyCode;

public class BattleViewController implements DataInitializable<Battle>{
    @FXML
    HBox root;
    @FXML
    HBox playerStatus;
    @FXML
    HBox enemyStatus;
    @FXML
    Button attackButton;
    @FXML
    Button spellButton;
    @FXML
    Button spellBtn1;
    @FXML
    Button spellBtn2;
    @FXML
    Button spellBtn3;
    @FXML
    Button spellBtn4;
    @FXML
    Button spellBtn5;
    @FXML
    Button defendButton;
    @FXML
    Button specialButton;
    @FXML
    Button itemButton;
    @FXML
    GridPane actionsPane;
    @FXML
    GridPane spellsPane;
    @FXML
    Button spellBack;
    @FXML
    TextFlow battleLog;
    @FXML
    ScrollPane scrollPane;

    Battle battle;
    LinkedList<EntityStatus> playerStatuses;
    LinkedList<EntityStatus> enemyStatuses;
    SelectableEntity selectedEntity;
    LinkedList<Button> actionButtons;
    LinkedList<Button> spellButtons;

    @Override
    public void initialize(Battle data) {
        this.actionButtons = new LinkedList<>(Arrays.asList(attackButton, spellButton, defendButton, specialButton, itemButton));
        this.spellButtons = new LinkedList<>(Arrays.asList(spellBtn1, spellBtn2, spellBtn3, spellBtn4, spellBtn5));
        this.battle = data;
        playerStatuses = new LinkedList<>();
        enemyStatuses = new LinkedList<>();
        
        root.setOnKeyReleased((event)->{
            switch(event.getCode()){
                case KeyCode.DIGIT1:
                    attackButton.fire();
                    break;
                case KeyCode.DIGIT2:
                    defendButton.fire();
                    break;
                case KeyCode.DIGIT3:
                    spellButton.fire();
                    break;
                case KeyCode.DIGIT4:
                    specialButton.fire();
                    break;
                case KeyCode.DIGIT5:
                    itemButton.fire();
                    break;
                default:
                    break;
            }
        });

        attackButton.setOnAction((event)->{
            try{
                this.battle.getBattleService().attack(selectedEntity.getEntity());
                this.handleTurnEnd();
            } catch(MissingTargetException e){
                e.printStackTrace();
            }
        });

        spellButton.setOnAction((event)->toggleSpellsPane());
        spellBack.setOnAction((event)->toggleSpellsPane());

        defendButton.setOnAction((event)->{
            this.battle.getBattleService().defend();
            this.handleTurnEnd();
        });

        specialButton.setOnAction((event)->{
            try{
                this.battle.getBattleService().special(selectedEntity.getEntity());
                this.handleTurnEnd();
            } catch(MissingTargetException e){
                e.printStackTrace();
            }
        });

        this.updateStatuses();
        this.handleTurnStart();
    }

    @Override
    public void postInitialize(){
        root.requestFocus();
    }

    public void toggleSpellsPane(){
        //TODO: slight optimization, check if current turn holder is the same as the last time this was run, in that case don't update spells
        for(Button b: spellButtons){ b.setVisible(false); }
        spellsPane.setVisible(!spellsPane.visibleProperty().get());
        LinkedList<Spell> spells = battle.getBattleService().getTurnHolder().getSpells();
        for(int i = 0; i < spells.size(); i++){
            spellButtons.get(i).setVisible(true);
            spellButtons.get(i).setText(spells.get(i).toString());
            // Workaround for setting the spells without using i as it cannot be final
            int spellId = i;
            spellButtons.get(i).setOnAction((event)->{
                try{
                    Button b = (Button)event.getSource();
                    System.out.println(b.getId());
                    if(selectedEntity == null) throw new MissingTargetException();
                    battle.getBattleService().spell(selectedEntity.getEntity(), spells.get(spellId));
                } catch(MissingTargetException e){
                    e.printStackTrace();
                } catch(MissingManaException e){
                    e.printStackTrace();
                }
            });
        }
        actionsPane.setVisible(!actionsPane.visibleProperty().get());
    }

    private void updateStatuses(){
        updateStatus(new LinkedList<Entity>(battle.getPlayers()), playerStatuses, playerStatus);
        updateStatus(new LinkedList<Entity>(battle.getEnemies()), enemyStatuses, enemyStatus);
    }

    private void updateStatus(LinkedList<Entity> entities, LinkedList<EntityStatus> statuses, HBox statusElement){
        if(entities.size() < statuses.size() || statuses.size() == 0){
            LinkedList<LinkedList<Node>> entityInfo = new LinkedList<>();
            // Add nodes to the entityInfo linked list, in order they are Button (name), Health and Mana
            for(Node n: statusElement.getChildren()){
                VBox vb = (VBox)n;
                entityInfo.add(new LinkedList<>(vb.getChildren()));
            }
            statuses = new LinkedList<>();
            for(int i = 0; i < entities.size(); i++){
                Entity entity = entities.get(i);

                statuses.add(new EntityStatus(new SelectableEntity((Button)entityInfo.get(i).get(0), entity, this), (Labeled)entityInfo.get(i).get(1), (Labeled)entityInfo.get(i).get(2),
                entity.getName(), entity.getStat(EntityStats.HEALTH), entity.getStat(EntityStats.MAXHEALTH),
                entity.getStat(EntityStats.MANA), entity.getStat(EntityStats.MAXMANA)));
            }
            entityInfo = null;
        }
        else{
            for(int i = 0; i < entities.size(); i++){
                statuses.get(i).setHealth(entities.get(i).getStat(EntityStats.HEALTH));
                statuses.get(i).setMaxHealth(entities.get(i).getStat(EntityStats.MAXHEALTH));
                statuses.get(i).setMana(entities.get(i).getStat(EntityStats.MANA));
                statuses.get(i).setMaxMana(entities.get(i).getStat(EntityStats.MAXMANA));
            }
        }
    }

    private void handleTurnStart(){
        this.disableButtons();
        if(!battle.getBattleService().turnStart()){
            this.enableButtons();
        }
        else this.handleTurnEnd();
    }

    private void handleTurnEnd(){
        if(this.battle.isFinished()){
            try{
                ViewDispatcher.getInstance().returnToGame();
            } catch(ViewException e){
                e.printStackTrace();
            }
        }
        else{
            battle.getBattleService().turnEnd();
            this.setSelected(null);
            this.updateStatuses();
            this.handleTurnStart();
        }
    }

    public void setSelected(SelectableEntity e){
        if(selectedEntity != null){
            this.selectedEntity.getButton().getStyleClass().remove("entitySelected");
            this.selectedEntity.getButton().getStyleClass().add("entityButton");
        }
        this.selectedEntity = e;
        if(selectedEntity != null){
            this.selectedEntity.getButton().getStyleClass().remove("entityButton");
            this.selectedEntity.getButton().getStyleClass().add("entitySelected");
        }
    }

    private void disableButtons(){
        for(Button b: this.actionButtons){ b.setDisable(true); }
    }

    private void enableButtons(){
        for(Button b: this.actionButtons){ b.setDisable(false); }
    }
    
}
