package it.univaq.pathofdungeons.controller;

import java.util.Arrays;
import java.util.LinkedList;

import it.univaq.pathofdungeons.domain.Game;
import it.univaq.pathofdungeons.domain.dungeon.DungeonDirections;
import it.univaq.pathofdungeons.domain.dungeon.rooms.RoomTypes;
import it.univaq.pathofdungeons.domain.entity.EntityStats;
import it.univaq.pathofdungeons.domain.entity.player.Player;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class GameViewController implements DataInitializable<Game>{
    @FXML
    Label player1Name;
    @FXML
    Label player1Health;
    @FXML
    Label player1Mana;
    @FXML
    Label player2Name;
    @FXML
    Label player2Health;
    @FXML
    Label player2Mana;
    @FXML
    Label player3Name;
    @FXML
    Label player3Health;
    @FXML
    Label player3Mana;
    @FXML
    Label player4Name;
    @FXML
    Label player4Health;
    @FXML
    Label player4Mana;
    @FXML
    GridPane dungeonMap;
    @FXML
    Button moveLeft;
    @FXML
    Button moveRight;
    @FXML
    Button moveUp;
    @FXML
    Button moveDown;

    private Game game;
    private Label[][] dungeonGrid;

    @FXML
    public void initialize(){ }

    @Override
    public void initialize(Game data){
        this.game = data;
        LinkedList<Label[]> playerInfo = new LinkedList<>(Arrays.asList(new Label[] {player1Name, player1Health, player1Mana}, 
        new Label[] {player2Name, player2Health, player2Mana}, new Label[] {player3Name, player3Health, player3Mana}, 
        new Label[] {player4Name, player4Health, player4Mana}));
        LinkedList<PlayerStatus> playerStatuses = new LinkedList<>();
        for(int i = 0; i < game.getPlayers().size(); i++){
            Label name = playerInfo.get(i)[0];
            Label health = playerInfo.get(i)[1];
            Label mana = playerInfo.get(i)[2];
            Player player = game.getPlayers().get(i);
            playerStatuses.add(new PlayerStatus(name, health, mana, player.getName(), 
            player.getStat(EntityStats.HEALTH), player.getStat(EntityStats.MAXHEALTH), 
            player.getStat(EntityStats.MANA), player.getStat(EntityStats.MAXMANA)));
        }
        playerInfo = null;
        dungeonGrid = new Label[dungeonMap.getColumnCount()][dungeonMap.getRowCount()];
        for(int i = 0; i < dungeonGrid.length; i++){
            for(int j = 0; j < dungeonGrid[i].length; j++){
                dungeonGrid[i][j] = new Label();
                dungeonMap.add(dungeonGrid[i][j], i, j);
            }
        }
        renderDungeon();
        moveLeft.setOnAction((event)->{ game.getDungeon().getDungeonService().movePlayers(DungeonDirections.LEFT); renderDungeon();});
        moveUp.setOnAction((event)->{ game.getDungeon().getDungeonService().movePlayers(DungeonDirections.UP); renderDungeon();});
        moveDown.setOnAction((event)->{ game.getDungeon().getDungeonService().movePlayers(DungeonDirections.DOWN); renderDungeon();});
        moveRight.setOnAction((event)->{ game.getDungeon().getDungeonService().movePlayers(DungeonDirections.RIGHT); renderDungeon();});
    }

    /**
     * Takes a grid representation of the rooms surrounding the current room and
     * uses it to replace objects in the grid with assets corresponding to the room type
     */
    private void renderDungeon(){
        //In case of a rectangular map ignore additional rows/columns and revert to a square
        int size = dungeonMap.getColumnCount() == dungeonMap.getRowCount() ? dungeonMap.getColumnCount() : Math.min(dungeonMap.getColumnCount(), dungeonMap.getRowCount());
        RoomTypes[][] typesMap = game.getDungeon().getDungeonService().getRoomGrid(size);
        for(int i = 0; i < typesMap.length; i++){
            for(int j = 0; j < typesMap[i].length; j++){
                if(typesMap[i][j] == null) {
                    dungeonGrid[i][j].setVisible(false);
                    continue;
                }
                switch(typesMap[i][j]){
                    case BASIC:
                        dungeonGrid[i][j].setVisible(true);
                        dungeonGrid[i][j].setText("[B]");
                        break;
                    case SECRET:
                        dungeonGrid[i][j].setVisible(true);
                        dungeonGrid[i][j].setText("[S]");
                        break;
                    case SHOP:
                        dungeonGrid[i][j].setVisible(true);
                        dungeonGrid[i][j].setText("[$]");
                        break;
                    case UNEXPLORED:
                        dungeonGrid[i][j].setVisible(true);
                        dungeonGrid[i][j].setText("[?]");
                        break;
                    case NPC:
                        dungeonGrid[i][j].setVisible(true);
                        dungeonGrid[i][j].setText("[N]");
                        break;
                    case COMBAT:
                        dungeonGrid[i][j].setVisible(true);
                        dungeonGrid[i][j].setText("[C]");
                        break;
                    case BOSS:
                        dungeonGrid[i][j].setVisible(true);
                        dungeonGrid[i][j].setText("[B]");
                        break;
                    case CORRIDORH:
                        dungeonGrid[i][j].setVisible(true);
                        dungeonGrid[i][j].setText("=");
                        break;
                    case CORRIDORV:
                        dungeonGrid[i][j].setVisible(true);
                        dungeonGrid[i][j].setText("| |");
                        break;
                    case NONE:
                        dungeonGrid[i][j].setVisible(false);
                        break;
                }
            }
        }
    }
    
}
