package gui;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.ArrayList;

import javafx.application.Platform;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;

import javafx.geometry.Insets;

import javafx.scene.Group;
import javafx.scene.control.CheckMenuItem;
import javafx.scene.control.ContextMenu;
import javafx.scene.control.MenuItem;
import javafx.scene.control.ScrollPane;
import javafx.scene.effect.ColorAdjust;
import javafx.scene.image.Image;
import javafx.scene.image.ImageView;
import javafx.scene.layout.AnchorPane;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;

import javafx.scene.paint.Paint;
import javafx.scene.shape.Circle;

import javafx.scene.text.Text;

import sales.Customer;
import sales.Purchase;
import sales.Refund;

public class CustomersController extends Loader{
	
	@FXML
	private BorderPane borderPane;
    @FXML
    private ImageView addIcon;

    @FXML
    private GridPane gridPane;
    
    @FXML
    private ScrollPane scrollPane;
    
    private static final int MAX_CUSTOMERS = 100;
    
    protected GridPane grid;
    
    private Group[] group = new Group[MAX_CUSTOMERS];
    
    private int count = 0;
    
    protected static ArrayList<Customer> customers = new ArrayList<>();
    
    /**
     * Method which allow to add a customer when pressing the '+' icon
     * @throws IOException
     */
    
    public void addCustomer() throws IOException {
    	count++;
    	customers.add(new Customer(count, "Customer name", "", "07x"));
    
    	
    	grid.getChildren().clear();
    	updateScreen();

    	
    }

    /**
     * A method that updates the customer transactions arrayList since the application does add and remove transactions we can't just delete
     * a transaction from the customer transactions arraylist; therefore we call this method to update the arraylist of transactions
     * @param name
     */
    public void updateCustomerTransaction() {
    	
    	// updating Customers transactions
    	
    	Loader.customers.get(whoIsSelected).clearTransaction();
    	
    	for (Purchase p : purchasesSales.values()) {
    		if(p.getCustomer() == whoIsSelected) {
    			Loader.customers.get(whoIsSelected).transact(p);
    		}
    	
    	}
    	for (Refund r : refunds.values()) {
    		if(r.getCustomer() == whoIsSelected) {
    			Loader.customers.get(whoIsSelected).transact(r);
    		}
    	
    	}
    	
/**
 * A method required to select the customer on which add and or remove transaction from it
 */

    }
    public void whoIsSelected(String name) {
    	
    	Loader.whoIsSelected = name;

    }
    
/**
 * A method to update the customer list on screen after exiting from or entering in the customer section 
 * @throws FileNotFoundException
 */
    public void updateScreen() throws FileNotFoundException {
    	
    	Loader.customers.clear();

    	
    	for (int i = 0; i < customers.size(); i++) {
    		
    		// Update HashMap of customers
    		Loader.customers.put(customers.get(i).getName(), customers.get(i));
    	
    		
    		Image image = new Image(new FileInputStream("resources/icons/customer.png")); 

        	Text name = new Text();
        	name.setText(customers.get(i).getName());
        	
        	name.setX(105);
        	name.setY(0);
        	ImageView imageView = new ImageView(image); 
        	imageView.setFitWidth(100);
        	imageView.setFitHeight(100);
        	imageView.setY(-50);
        	Circle circle = new Circle();
        	circle.setRadius(50);
        	circle.setCenterX(50);
        	circle.setFill(Paint.valueOf("#0D824A"));

            int size = grid.getChildren().size();
            int columnPosition = size % 3; 
            int rowPosition = size / 3;
             
            
            group[count] = new Group();
            group[count].getChildren().addAll(circle, imageView, name);
            grid.add(group[count], columnPosition, rowPosition);

            setEventHandlerMouseClicked(group[count], i);
          
    	}
   
    }
/**
 * A method to setup event handler when a double click on the customer icon to select it or if edit or delete is required    
 * @param group
 * @param position
 */
    public void setEventHandlerMouseClicked(Group group, int position) {
    	  ColorAdjust adjust = new ColorAdjust();
    	  
      	  group.setOnMouseEntered(event -> {
      		  
	            adjust.setBrightness(0.5);
	            group.setEffect(adjust);

            });
      	  
      	  group.setOnMouseExited(event -> {
      		  
	      		adjust.setBrightness(0);
	      		group.setEffect(adjust);
      	  });
      	  
      	  group.setOnMouseClicked(event -> {
      		  	
      		  	ContextMenu contextMenu = new ContextMenu();
      		  	MenuItem edit = new MenuItem("edit");
      		  	MenuItem delete = new MenuItem("delete");
      		  	MenuItem getTotal = new MenuItem("get total");
      		  	CheckMenuItem selected = new CheckMenuItem("select");	
      		  
      		  	contextMenu.getItems().addAll(edit, delete, getTotal, selected);

      	        contextMenu.show(group, event.getScreenX(), event.getScreenY());	
      	        event.consume();
      	     
      	        selected.setOnAction(e -> {
      	        	
      	        
      	        	whoIsSelected(customers.get(position).getName());
      	        	adjust.setBrightness(0.5);
      	          	group.setEffect(adjust);
      	        });
      	        edit.setOnAction(e -> {
      	        	
      	        	FXMLLoader loader = null;
      	        	AnchorPane anchorPane = new AnchorPane();
					try {
						loader = loadFXMLResources("/gui/resources/EditCustomerInfo.fxml");
						anchorPane = loader.load();
	      	        	
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
			      	editCustomerInfoController.setPosition(position);
			      	editCustomerInfoController.initialize();
      	        	mainController.centreView.getChildren().clear();
      	        	mainController.centreView.getChildren().add(anchorPane);
      	  
      	        	
      	        });
      	      	delete.setOnAction(e -> {
      	      		customers.remove(position);
      	      		try {
						menuController.customersButtonClicked();
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
      	      	});
      	      	getTotal.setOnAction(e -> {
      	      	
      	 
      	      		// set the total window 
      	      		try {

      	      		updateCustomerTransaction();
      	      		
      	      		FXMLLoader loader = loadFXMLResources("/gui/resources/TotalAmountPopUp.fxml");
      	      		AnchorPane total = loader.load();
      	      		mainController.centreView.getChildren().add(total);
      	      		totalAmountPopUpController.setAmountField((Loader.customers.get(customers.get(position).getName()).getTotal()));
      	      		totalAmountPopUpController.setCustomerNameField(customers.get(position).getName());
      	      		Platform.runLater(() -> { 
      	      		    total.setLayoutX((mainController.centreView.getWidth() - total.getWidth()) / 3);
      	      		    total.setLayoutY((mainController.centreView.getHeight() - total.getHeight()) / 4);
      	      		});
      	      			
					} catch (IOException e1) {
						// TODO Auto-generated catch block
						e1.printStackTrace();
					}
      	      		
      	      	
      	      		
      	      	});
      		  	
      		  	
      		  
      	  });
      	  
     	
      	
      }
/**
 * A method to initialise the customer controller when initialised 
 */
    
    public void initialize() {
    	
    	
    	setCustomersController(this);
    	
        if (scrollPane.getContent() == null) {
            grid = new GridPane();
            grid.setHgap(300);
            grid.setVgap(30);
            grid.setPadding(new Insets(30)); 
            scrollPane.setContent(grid);
        } else {
            grid = (GridPane) scrollPane.getContent();
        }
    	
    
      
    }
}
