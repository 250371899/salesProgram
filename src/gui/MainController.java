package gui;

import java.io.IOException;

import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;

import javafx.scene.layout.Pane;
import javafx.scene.layout.VBox;
import javafx.util.Duration;


public class MainController extends Loader{

	    @FXML
	    private Pane bottomView;

	    @FXML 
	    protected AnchorPane centreView;

	    @FXML
	    private AnchorPane leftView;

	    @FXML
	    private ImageView menuButton;
	    
	    private boolean isMenuClicked = true;
/**
 * A method that shows/hide the menu when the three lines icon for menu is clicked	    
 */
	    public void showMenu() {
	    	
	    	TranslateTransition menu = new TranslateTransition(Duration.millis(2000), mainController.leftView);
	    	
	    	if(isMenuClicked) {
	    		//close
	    		isMenuClicked=false;
	    		leftView.setTranslateX(-300);
	    		leftView.setVisible(false);
	    		menuController.setInitialPosition();
	    		
	    		
	    		
	    	}else {
	    		//open
	    		menuController.setInitialPosition();
	    		leftView.setVisible(true);
	    		isMenuClicked=true;
	    		leftView.setTranslateX(0);
	    	}
	    	
	    	menu.play();
	    }
/**
 * A method that initialise the mainController when loaded in the program 	    
 * @throws IOException
 */
	    public void initialize() throws IOException {
	    	
	    	setMainController(this);
	    	FXMLLoader menuView = loadFXMLResources("/gui/resources/MenuView.fxml");
	    	VBox menuVBox = menuView.load();
	    	leftView.getChildren().clear();
	    	leftView.getChildren().add(menuVBox);

	    }

   
}
