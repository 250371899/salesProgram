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

import sales.Refund;


public class RefundsController extends Loader{


    @FXML
    private ImageView addIcon;

    @FXML
    private TableColumn<Refund, LocalDate> date;

    @FXML
    private TableColumn<Refund, String> reason;

    @FXML
    private TableView<Refund> table;

    @FXML
    private TableColumn<Refund, Integer> transactionID;

    @FXML
    private TableColumn<Refund, Integer> value;
    
    private ObservableList<Refund> observableRefunds = FXCollections.observableArrayList();
 
/**
 * Method that adds a new refund transaction
 * @throws IOException
 */
    public void add() throws IOException {
    	
    	if (Loader.whoIsSelected != null) {
	 	FXMLLoader loader = loadFXMLResources("/gui/resources/NewRefunds.fxml");
	 	AnchorPane anchorPane = new AnchorPane();
	 	anchorPane = loader.load();
	 	mainController.centreView.getChildren().clear();
	 	mainController.centreView.getChildren().add(anchorPane);
    	}else {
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
    		        menuController.refund();
    		    } catch (IOException e) {
    		        e.printStackTrace();
    		    }
    		});
    		pause.play();
    	}
    }
/**
 * Method that updates the refund table    
 */
    public void updateTable() {
    	
        observableRefunds.clear();
        observableRefunds.addAll(Loader.refunds.values());
    	
    	date.setCellValueFactory(new PropertyValueFactory<>("date"));
		transactionID.setCellValueFactory(new PropertyValueFactory<>("transactionID"));
		
		reason.setCellValueFactory(new PropertyValueFactory<>("reason"));
		value.setCellValueFactory(new PropertyValueFactory<>("value"));

		table.setItems(observableRefunds);
    
		table.setRowFactory(tv -> {
            TableRow<Refund> row = new TableRow<>();
            row.setOnMouseClicked(event -> {
                if (!row.isEmpty() && event.getButton() == MouseButton.PRIMARY && event.getClickCount() == 2) {
                   
            	  	ContextMenu contextMenu = new ContextMenu();
          		  	MenuItem edit = new MenuItem("edit");
          		  	MenuItem delete = new MenuItem("delete");
          		  	contextMenu.getItems().addAll(edit, delete);
          		  	contextMenu.show(row, event.getScreenX(), event.getScreenY());
                 
          		  		
          		  		edit.setOnAction(e -> {
          		  			
          		  			
          		  			
          		  			try {
								FXMLLoader loader = loadFXMLResources("/gui/resources/NewRefunds.fxml");
								AnchorPane anchorPane = new AnchorPane();
								anchorPane = loader.load();
								mainController.centreView.getChildren().clear();
								mainController.centreView.getChildren().add(anchorPane);
								
								
								// add logic to retrieve the data on the array into the fxml file
								
								
								Refund a = table.getSelectionModel().getSelectedItem();
								newRefundsController.setDateField(a.getDate());
					
								newRefundsController.setDescriptionField(a.getDescription());
								newRefundsController.setPriceField(a.getValue());
								
								// editing logic for saving the new data
								NewRefundsController.currentTransactionID = a.getTransactionID();
								NewRefundsController.isEditing = true;
								
								
								
							} catch (IOException e1) {
								// TODO Auto-generated catch block
								e1.printStackTrace();
							}
          		  			
          		  		});
          		  		
          		  		delete.setOnAction(e -> {
          		  	
          		  			Refund a = table.getSelectionModel().getSelectedItem();
          		  			
          		  			Loader.refunds.remove(a.getTransactionID());
          		  			try {
								menuController.refund();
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
 * Method that initialise the refund controller    
 */
    public void initialize() {
    	
    	Loader.setRefundsController(this);
    	
    }

	
}
