package it.univaq.pathofdungeons.controller;

import java.util.HashMap;

import it.univaq.pathofdungeons.domain.entity.EntityInventory;
import it.univaq.pathofdungeons.domain.items.EquipSlots;
import it.univaq.pathofdungeons.view.ViewDispatcher;
import it.univaq.pathofdungeons.view.ViewException;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.layout.GridPane;

public class InventoryViewController implements DataInitializable<EntityInventory>{

    @FXML
    GridPane inventoryGrid;
    @FXML
    Label helmetSlot;
    @FXML
    Label weaponSlot;
    @FXML
    Label chestpieceSlot;
    @FXML
    Label leftringSlot;
    @FXML
    Label rightringSlot;
    @FXML
    Label beltSlot;
    @FXML
    Label bootsSlot;
    @FXML
    Label glovesSlot;
    @FXML
    Button backBtn;

    HashMap<EquipSlots, Label> inventory;

    @Override
    public void initialize(EntityInventory data) {
        System.out.println(data);
        this.initializeMap();
        for(EquipSlots es: EquipSlots.values()){
            if(data.getItemSlot(es) != null) this.inventory.get(es).setText(data.getItemSlot(es).getName());
        }
        backBtn.setOnAction((event)->{
            try{
                ViewDispatcher.getInstance().returnToGame();
            } catch(ViewException e){
                e.printStackTrace();
            }
            
        });
    }

    private void initializeMap(){
        this.inventory = new HashMap<>();
        this.inventory.put(EquipSlots.HELMET, helmetSlot);
        this.inventory.put(EquipSlots.BELT, beltSlot);
        this.inventory.put(EquipSlots.BOOTS, bootsSlot);
        this.inventory.put(EquipSlots.CHESTPIECE, chestpieceSlot);
        this.inventory.put(EquipSlots.GLOVES, glovesSlot);
        this.inventory.put(EquipSlots.LRING, leftringSlot);
        this.inventory.put(EquipSlots.RRING, rightringSlot);
        this.inventory.put(EquipSlots.WEAPON, weaponSlot);
    }
    
}
