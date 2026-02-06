package gui;


import java.io.IOException;
import java.time.LocalDate;

import javafx.animation.PauseTransition;
import javafx.application.Platform;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableRow;
import javafx.scene.control.TableView;
import javafx.scene.control.cell.PropertyValueFactory;
import javafx.scene.image.ImageView;
import javafx.scene.input.MouseButton;
import javafx.scene.layout.AnchorPane;

import javafx.util.Duration;
import sales.Product;
import sales.Purchase;

public class SalesOfProductsController extends Loader{
	
    @FXML
    private ImageView addIcon;
    
    @FXML
    private TableView<Purchase> table;

    @FXML
    private TableColumn<Purchase, LocalDate> date;

    @FXML
    private TableColumn<Purchase, String> description;

    @FXML
    private TableColumn<Purchase, Integer> value;

    @FXML
    private TableColumn<Purchase, Integer> quantity;

    @FXML
    private TableColumn<Purchase, Integer> transactionID;
    
    @FXML
    private TableColumn<Purchase, Integer> weight;
    
    private ObservableList<Purchase> observableProducts = FXCollections.observableArrayList();
 
/**
 * Method that adds a new sale of product    
 * @throws IOException
 */
    public void addIconClicked() throws IOException {

		
    	if (Loader.whoIsSelected != null) {
    		// Display input window
    		FXMLLoader loader = loadFXMLResources("/gui/resources/NewSaleOfProduct.fxml");
    		AnchorPane entriesMenu = new AnchorPane();
    		entriesMenu = loader.load();
    		mainController.centreView.getChildren().clear();
    		mainController.centreView.getChildren().add(entriesMenu);
    	}else
    	{
    		// Display error message
    		FXMLLoader loader = loadFXMLResources("/gui/resources/warning.fxml");
    		AnchorPane warning = loader.load();
    		mainController.centreView.getChildren().add(warning);

    		Platform.runLater(() -> { 
    		    warning.setLayoutX((mainController.centreView.getWidth() - warning.getWidth()) / 3);
    		    warning.setLayoutY((mainController.centreView.getHeight() - warning.getHeight()) / 4);
    		});

    		PauseTransition pause = new PauseTransition(Duration.seconds(2));
    		pause.setOnFinished(event -> {
    		    mainController.centreView.getChildren().remove(warning);
    		    try {
    		        menuController.newSaleOfProductsClicked();
    		    } catch (IOException e) {
    		        e.printStackTrace();
    		    }
    		});
    		pause.play();
   
    		
    		
    	}

		
	}
    
/**
 * Method that updates the sale of product controller
 */
    public void updateTable() {

    
    	observableProducts.clear();

    	for (Purchase p : Loader.purchasesSales.values()) {
    
    	    if (p.getItem() instanceof Product) {  
    	        observableProducts.add(p);
    	    }
    	}
    	
    	date.setCellValueFactory(new PropertyValueFactory<>("date"));
		transactionID.setCellValueFactory(new PropertyValueFactory<>("transactionID"));
		quantity.setCellValueFactory(new PropertyValueFactory<>("quantity"));
		description.setCellValueFactory(new PropertyValueFactory<>("description"));
		value.setCellValueFactory(new PropertyValueFactory<>("value"));
		weight.setCellValueFactory(new PropertyValueFactory<>("weight"));
		table.setItems(observableProducts);
		
		
		table.setRowFactory(tv -> {
            TableRow<Purchase> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                   
            	  	ContextMenu contextMenu = new ContextMenu();
          		  	MenuItem edit = new MenuItem("edit");
          		  	MenuItem delete = new MenuItem("delete");
          		  	contextMenu.getItems().addAll(edit, delete);
          		  	contextMenu.show(row, event.getScreenX(), event.getScreenY());
                 
          		  		
          		  		edit.setOnAction(e-> {
          		  			
          		  			
          		  			
          		  			try {
								FXMLLoader loader = loadFXMLResources("/gui/resources/NewSaleOfProduct.fxml");
								AnchorPane anchorPane = new AnchorPane();
								anchorPane = loader.load();
								mainController.centreView.getChildren().clear();
								mainController.centreView.getChildren().add(anchorPane);
								
								
								// add logic to retrieve the data on the array from the fxml window
								
								
								Purchase a = table.getSelectionModel().getSelectedItem();
								newSalesOfProductsController.setDateField(a.getDate());
								newSalesOfProductsController.setDescriptionField(a.getDescription());
								newSalesOfProductsController.setQuantityField(a.getQuantity());
								newSalesOfProductsController.setWeight(a.getWeight());
								newSalesOfProductsController.setPriceField(a.getValue());
								newSalesOfProductsController.setTransactionID(a.getTransactionID());
								// editing logic for saving the new data
								NewSalesOfProductsController.currentTransactionID = a.getTransactionID();
								NewSalesOfProductsController.isEditing = true;
								
								
								
							} catch (IOException e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
          		  			
          		  		});
          		  		
          		  		delete.setOnAction(e -> {
          		  		
          		  			Purchase a = table.getSelectionModel().getSelectedItem();
          		  			
          		  			Loader.purchasesSales.remove(a.getTransactionID());
          		  			try {
								menuController.newSaleOfProductsClicked();
							} catch (IOException e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
          		  			
          		  		});
			          		   	
			        }
			      });
			     return row;
			     });
		   
    }
    
/**
 * Method that initialise the sales of products controller  
 */
	public void initialize() {
		
		setSalesOfProductsController(this);
	}

	
}
