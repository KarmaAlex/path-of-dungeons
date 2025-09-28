package it.univaq.pathofdungeons.controller;

import it.univaq.pathofdungeons.domain.dungeon.DungeonSizes;
import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

public class MainMenuController {

    @FXML
    private Button nameButton;
    @FXML
    private TextField nameInput;
    @FXML
    private ChoiceBox<Integer> sizeInput;

    /*
     * As noted in the javafx documentation implementing the Initializable interface is deprecated,
     * the preferred method is assigning the controller in the FXML file and defining the initialize method
     * with the correct annotation
     */
    @FXML
    public void initialize(){
        for(DungeonSizes ds: DungeonSizes.values()){
            sizeInput.getItems().add(ds.size());
        }
    }
}
