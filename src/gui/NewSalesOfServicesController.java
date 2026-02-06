package gui;


import java.io.IOException;
import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;
import sales.Purchase;

import sales.Service;


public class NewSalesOfServicesController extends Loader {

    @FXML
    private DatePicker dateSelector;
    
    @FXML
    private TextField quantityField;
    
    @FXML
    private Text transactionIDField;

    @FXML
    private TextField descriptionField;

    @FXML
    private TextField priceField;
    
    protected static int currentTransactionID;
    
    protected static boolean isEditing = false;
    
   
    public void setDateField(LocalDate date) {
    	dateSelector.setValue(date);
    }
    public void setQuantityField(int quantity) {
    	
    	quantityField.setText(Integer.toString(quantity));
    }
    
    public void setTransactionIDField(String transactionID) {
    	
    	transactionIDField.setText(transactionID);
    }
    
    public void setDescriptionField(String description) {
    	
    	descriptionField.setText(description);
    }
    
    public void setPriceField(int price) {
    	priceField.setText(Integer.toString(price));
    }
    
/**
 * Method that saves the information written on fields into the Saleable array	    
 * @throws IOException
 */   
    public void saveButtonClicked() throws IOException {
    	

    // create a Saleable item
    	
    	Loader.saleablesSales.add(new Service(
    			Integer.parseInt(priceField.getText())));
    	
		if (isEditing) {	

			Loader.purchasesSales.remove(currentTransactionID);
	
			isEditing = false;
			
	    	Loader.purchasesSales.put((int)currentTransactionID,
	    			new Purchase(Loader.saleablesSales.getLast(),
	    					Integer.parseInt(quantityField.getText()),
	    					(int)currentTransactionID,
	    					dateSelector.getValue(),
	    					descriptionField.getText(), whoIsSelected));
	
		}else {			
		    // create a Purchase item 

	    	Loader.purchasesSales.put((Loader.purchasesSales.size()+Loader.purchasesPurchase.size()+refunds.size()+1),
	    			new Purchase(Loader.saleablesSales.getLast(),
	    					Integer.parseInt(quantityField.getText()),
	    					(Loader.purchasesSales.size()+Loader.purchasesPurchase.size()+refunds.size()+1),
	    					dateSelector.getValue(),
	    					descriptionField.getText(), whoIsSelected));
		}
    
		// updating Customers transactions

		Purchase lastSale = null;
		for (Purchase p : purchasesSales.values()) {
		    lastSale = p;
		}

		Loader.customers.get(whoIsSelected).transact(lastSale);
    	menuController.newSaleOfServicesClicked();
    
 
    }
/**
 * Method that returns back to previous screen when cancel button is clicked
 * @throws IOException
 */
    public void cancelButtonClicked() throws IOException {
    	
    	menuController.newSaleOfServicesClicked();
    	isEditing = false;
    }
    
    
/**
 * Method that initialise this controller when initialised at the first time
 */   
    public void initialize() {
    	
    	transactionIDField.setText(Integer.toString(Loader.purchasesSales.size()+Loader.purchasesPurchase.size()+refunds.size() +1));
    	setNewSalesOfServicesController(this);
    	
    }
    
    
   
}
