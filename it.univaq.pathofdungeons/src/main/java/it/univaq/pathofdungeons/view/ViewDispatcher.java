package it.univaq.pathofdungeons.view;

import java.io.IOException;

import it.univaq.pathofdungeons.domain.Game;
import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;

public class ViewDispatcher {

    private static final String BASE = "/views/";
    private static final String SUFFIX = ".fxml";

    private Stage stage;
    private static ViewDispatcher viewDispatcher = new ViewDispatcher();

    private ViewDispatcher(){}

    public static ViewDispatcher getInstance(){ return viewDispatcher; }

    public void mainMenu(Stage stage) throws ViewException{
        this.stage = stage;
        Parent mainMenu = loadView("mainMenu").getView();
        Scene scene = new Scene(mainMenu);
        this.stage.setScene(scene);
        this.stage.show();
    }

    public void gameView(Game game) throws ViewException{
        View<Game> view = loadView("gameView");
        view.getController().initialize(game);
        Parent gameMenu = view.getView();
        Scene scene = new Scene(gameMenu);
        this.stage.setScene(scene);
        this.stage.show();
    }

    private <T> View<T> loadView(String viewName) throws ViewException {
		try {
			FXMLLoader loader = new FXMLLoader(getClass().getResource(BASE + viewName + SUFFIX));
			Parent parent = (Parent) loader.load();
			return new View<T>(parent, loader.getController());

		} catch (IOException ex) {
			throw new ViewException(ex);
		}
	}
}
