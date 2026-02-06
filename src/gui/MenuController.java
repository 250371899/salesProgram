package gui;

import java.io.IOException;
import javafx.util.Duration;

import javafx.animation.TranslateTransition;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.VBox;
import javafx.scene.shape.Circle;
import javafx.scene.text.Text;

public class MenuController extends Loader {
	
	   @FXML
	    private Text businessNameText;

	    @FXML
	    private Circle circleIcon;

	    @FXML
	    private ImageView clientIcon;

	    @FXML
	    private Text clientText;

	    @FXML
	    private AnchorPane clientsButton;

	    @FXML
	    private ImageView exitIcon;

	    @FXML
	    private VBox menuVBox;

	    @FXML
	    private AnchorPane newPurchasesButton;

	    @FXML
	    private ImageView newPurchasesIcon;

	    @FXML
	    private Text newPurchasesText;

	    @FXML
	    private AnchorPane newRefundsButton;

	    @FXML
	    private AnchorPane newSaleProductsButton;

	    @FXML
	    private AnchorPane newSaleServicesButton;

	    @FXML
	    private ImageView newSalesIcon;

	    @FXML
	    private Text newSalesProductsIcon;

	    @FXML
	    private Text newSalesServicesIcon;

	    @FXML
	    private ImageView refundsIcon;

	    @FXML
	    private Text refundsText;

	    @FXML
	    private AnchorPane salesButton;

	    @FXML
	    private ImageView salesIcon;

	    @FXML
	    private Text salesText;

	    @FXML
	    private ImageView settingsIcon;

	    @FXML
	    private ImageView storeIcon;

	    @FXML
	    private ImageView transactionIcon;

	    @FXML
	    private Text transactionText;
	    
	    @FXML
	    private AnchorPane newPurchaseOfProductsButton;
	    
	    @FXML
	    private AnchorPane newPurchaseOfServicesButton;

	    @FXML
	    private AnchorPane transactionsButton;
	    
	    private boolean isSalesClicked = false;
	    private boolean isPurchasesClicked = false;
	    private boolean isTransactionButtonClicked = false;

/**
 * A method that opens the customer list when clicked the customers icon from the menu
 */
	    public void customersButtonClicked() throws IOException {
	    	
	    	FXMLLoader loader = loadFXMLResources("/gui/resources/CustomerView.fxml");
	    	BorderPane pane = new BorderPane();
	    	pane = loader.load();
	    	setInitialPosition();

	    	mainController.centreView.getChildren().clear();
	    	mainController.centreView.getChildren().add(pane);
	    	customersController.updateScreen();
	    	
	    }
/**
 * Method that restore the menu to its initial position for graphics purpose	    
 */
	    public void setInitialPosition() {
	    	isSalesClicked = false;
	   	    isTransactionButtonClicked = false;
	    	salesButton.setVisible(false);
	    	newSaleProductsButton.setVisible(false);
	    	newSaleServicesButton.setVisible(false);
	    	newPurchasesButton.setVisible(false);
	    	newPurchaseOfProductsButton.setVisible(false);
	    	newPurchaseOfServicesButton.setVisible(false);
	    	
	    	newRefundsButton.setTranslateY(-390);
	    }
/**
 * Method that opens the sale or purchase submenus	    
 */
	    public void transactionsButtonClick() {
	    	mainController.centreView.getChildren().clear();
	    	if(!isTransactionButtonClicked) {
	    		newSaleProductsButton.setVisible(false);
	    		newSaleServicesButton.setVisible(false);
	    		salesButton.setTranslateX(0);
	    		newPurchasesButton.setTranslateX(0);
	    		TranslateTransition sales = new TranslateTransition(Duration.millis(1000), salesButton);
	    		TranslateTransition purchases = new TranslateTransition(Duration.millis(1000), newPurchasesButton);
	    		newRefundsButton.setTranslateY(-265);
	    		newPurchasesButton.setTranslateY(-120);
	    		salesButton.setVisible(true);
	    		newPurchasesButton.setVisible(true);
	    		
	    		sales.setByX(60);
	    		purchases.setByX(60);
	    		sales.play();
	    		purchases.play();
	    		isTransactionButtonClicked=true;
	    	}else {
	    		setInitialPosition();
	    		isTransactionButtonClicked=false;
	    	}
	    }
/**
 * Method that shows the two options : new sale of product and new sale of service submenus
 */
	    public void salesButtonClick() {
	    	isPurchasesClicked = false;
	    	isSalesClicked=false;
	    	newPurchaseOfProductsButton.setVisible(false);
	    	newPurchaseOfServicesButton.setVisible(false);
	    	if(!isSalesClicked) {
	    	TranslateTransition products = new TranslateTransition(Duration.millis(1000), newSaleProductsButton);
	    	TranslateTransition services = new TranslateTransition(Duration.millis(1000), newSaleServicesButton);
	    	newSaleProductsButton.setTranslateX(45);
	    	newSaleServicesButton.setTranslateX(45);
	    	services.setByX(80);
	    	products.setByX(80);
	    	services.setCycleCount(1);
	    	products.setCycleCount(1);
	    	newRefundsButton.setTranslateY(-145);
	    	newPurchasesButton.setTranslateY(0);
	    	services.play();
	    	products.play();
	    	newSaleProductsButton.setVisible(true);
	    	newSaleServicesButton.setVisible(true);
	    	isSalesClicked=true;
	    	}else {
	    		isTransactionButtonClicked = false;
	    		transactionsButtonClick();
	    		isSalesClicked=false;
	    	}
	    	
	    }
/**
 * Method that shows the sale of services table of the customer selected	  
 * @throws IOException
 */
	    public void newSaleOfServicesClicked() throws IOException {
	    	

	    	FXMLLoader loader = loadFXMLResources("/gui/resources/TableSaleOfServices.fxml");
	    	
	    	BorderPane borderPane = new BorderPane();
	    	
	    	borderPane = loader.load();
	    	
	    	if(newSalesOfServicesController != null) {
	    		salesOfServicesController.updateTable();
	    	}
	    	
	    	mainController.centreView.getChildren().clear();
	    	
	    	mainController.centreView.getChildren().add(borderPane);
	    	
	    	menuController.setInitialPosition();
	    	
	    }
/**
 * Method that show the sale of products table of the customer selected	    
 * @throws IOException
 */
	    public void newSaleOfProductsClicked() throws IOException {
	    	
	    	FXMLLoader loader = loadFXMLResources("/gui/resources/TableSalesOfProducts.fxml");
	    	BorderPane borderPane = new BorderPane();
	    	borderPane = loader.load();
	    	
	    	if(newSalesOfProductsController != null) {
	    		salesOfProductsController.updateTable();
	    	}
	    	
	    	mainController.centreView.getChildren().clear();
	    	mainController.centreView.getChildren().add(borderPane);
	    	menuController.setInitialPosition();
	    }
/**
 * Method that show the two options (submenus) that are new purchase of products and new purchase of services.	    
 */
	    public void purchasesButtonClicked() {
	    	newSaleProductsButton.setVisible(false);
	    	newSaleServicesButton.setVisible(false);
	    	isPurchasesClicked = false;
	    	isSalesClicked=false;
	    	if(!isPurchasesClicked) {
	    	
	    		newPurchaseOfProductsButton.setVisible(true);
		    	newPurchaseOfServicesButton.setVisible(true);
		    	TranslateTransition products = new TranslateTransition(Duration.millis(1000), newPurchaseOfProductsButton);
		    	TranslateTransition services = new TranslateTransition(Duration.millis(1000), newPurchaseOfServicesButton);
		     	newPurchaseOfProductsButton.setTranslateY(-120);
		    	newPurchaseOfServicesButton.setTranslateY(-120);
		    	newPurchasesButton.setTranslateY(-120);
		    	newPurchaseOfProductsButton.setTranslateX(45);
		    	newPurchaseOfServicesButton.setTranslateX(45);
		    	services.setByX(80);
		    	products.setByX(80);
		    	services.setCycleCount(1);
		    	products.setCycleCount(1);
		    	newRefundsButton.setTranslateY(-120);
		    	
		    	services.play();
		    	products.play();
		    	newPurchaseOfProductsButton.setVisible(true);
		    	newPurchaseOfServicesButton.setVisible(true);
		    	isPurchasesClicked=true;
		    	}else {
		    		isTransactionButtonClicked = false;
		    	  	newPurchaseOfProductsButton.setVisible(false);
			    	newPurchaseOfServicesButton.setVisible(false);
		    		transactionsButtonClick();
		    		isPurchasesClicked=false;
		    	}  	
	    }
/**
 * Method that shows the table of purchase of products of he customer selected when clicked	    
 * @throws IOException
 */
	 public void newPurchaseOfProductsClicked() throws IOException {
		    	
		    	FXMLLoader loader = loadFXMLResources("/gui/resources/TablePurchaseOfProducts.fxml"); 
		    	BorderPane borderPane = new BorderPane();
		    	borderPane = loader.load();
		    	
		    	if(purchasesOfProductsController != null) {
		    		purchasesOfProductsController.updateTable();
		    	}
		    	
		    	mainController.centreView.getChildren().clear();
		    	mainController.centreView.getChildren().add(borderPane);
		    	menuController.setInitialPosition();
		    }
/**
 * Method that shows the table of purchase of service of the customer selected when clicked	 
 * @throws IOException
 */
	 public void newPurchaseOfServicesClicked() throws IOException {

	 	FXMLLoader loader = loadFXMLResources("/gui/resources/TablePurchaseOfServices.fxml");
	 	BorderPane borderPane = new BorderPane();
	 	borderPane = loader.load();
	 	
	 	if(purchasesOfServicesController != null) {
	 		purchasesOfServicesController.updateTable();
	 	}
	 	
	 	mainController.centreView.getChildren().clear();
	 	mainController.centreView.getChildren().add(borderPane);
	 	menuController.setInitialPosition();
	 }
/**
 * Method that shows the refund table of the customer selected	 
 * @throws IOException
 */
	 public void refund() throws IOException {
		 
		 	FXMLLoader loader = loadFXMLResources("/gui/resources/RefundsController.fxml");
		 	BorderPane borderPane = new BorderPane();
		 	borderPane = loader.load();
		 	if(refundsController != null) {
	    		refundsController.updateTable();
	    	}
		 	mainController.centreView.getChildren().clear();
		 	mainController.centreView.getChildren().add(borderPane);
		 	menuController.setInitialPosition();
		 	}
/**
 * Method that initialise the menuController when called.    
 * @throws IOException
 */
	    public void initialize() throws IOException {
	    	
	    	setMenuController(this);
	    	
	    	setInitialPosition();

	    	
	    	
	    }
	    
	    

}
