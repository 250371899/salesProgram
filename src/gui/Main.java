package gui;

/**
 * Sales scenario program
 * Part 3 of 3 - Programming portfolio and project
 * @author roberta mirci
 * @version 1.0
 */
 
import javafx.application.Application;
import javafx.fxml.FXMLLoader;             // To load FXML files
import javafx.scene.Parent;                // Root node loaded from FXML
import javafx.scene.Scene;                 // Scene to hold the UI
import javafx.stage.Stage;                 // Main application window


public class Main extends Application {
    @Override
    public void start(Stage primaryStage) {
        try {
            Parent root = FXMLLoader.load(getClass().getResource("/gui/resources/MainView.fxml"));
            Scene scene = new Scene(root, 1400,600);
       
            primaryStage.setScene(scene);
            primaryStage.show();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
	
	public static void main(String[] args) {
		launch(args);
	
	}
}
