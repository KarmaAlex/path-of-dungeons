package it.univaq.pathofdungeons;

import it.univaq.pathofdungeons.view.ViewDispatcher;
import it.univaq.pathofdungeons.view.ViewException;
import javafx.application.Application;
import javafx.stage.Stage;

public class Runner extends Application{
	/*TODO:
		add loading and saving
		add logging
		add other room types
		add boss(es)
		visuals for current effects
		add the ability to use items from the inventory outside battles
		add potions to possible loot from enemies
	 */

	public static void main(String[] args) {
		launch(args);
	}

	@Override
	public void start(Stage stage){
		try {
			ViewDispatcher viewDispatcher = ViewDispatcher.getInstance();
			if(this.getParameters().getRaw().size() > 0 && this.getParameters().getRaw().size() < 5){
				viewDispatcher.mainMenu(stage, this.getParameters().getRaw());
			}
			else {
				viewDispatcher.mainMenu(stage);
			}
		} catch (ViewException e){
			e.printStackTrace();
		}
	}
}
