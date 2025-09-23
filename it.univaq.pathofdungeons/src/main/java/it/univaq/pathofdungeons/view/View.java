package it.univaq.pathofdungeons.view;

import it.univaq.pathofdungeons.controller.MainMenuController;
import javafx.scene.Parent;

public class View<T> {
    private Parent view;
    private MainMenuController mainMenuController;

    public View(Parent view, MainMenuController mmc){
        this.view = view;
        this.mainMenuController = mmc;
    }

    public Parent getView(){ return view; }
    public void setView(Parent view){ this.view = view; }
    public MainMenuController getController() { return mainMenuController; }
	public void setController(MainMenuController controller) { this.mainMenuController = controller; }
}
