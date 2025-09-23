package it.univaq.pathofdungeons.controller;

import javafx.fxml.FXML;
import javafx.scene.control.Button;
import javafx.scene.control.ChoiceBox;
import javafx.scene.control.TextField;

public class MainMenuController {
    private static final int SIZE_SMALL = 50;
    private static final int SIZE_MEDIUM = 75;
    private static final int SIZE_LARGE = 100;

    @FXML
    private Button nameButton;
    @FXML
    private TextField nameInput;
    @FXML
    private ChoiceBox<Integer> sizeInput;

    /*
     * As noted in the javafx documentation implementing the Initializable interface is deprecated
     * the preferred method is assigning the controller and defining the initialize method
     * with the FXML annotation
     */
    @FXML
    public void initialize(){
        sizeInput.getItems().add(SIZE_SMALL);
        sizeInput.getItems().add(SIZE_MEDIUM);
        sizeInput.getItems().add(SIZE_LARGE);
    }
}
