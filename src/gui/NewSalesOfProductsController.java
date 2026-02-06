package gui;

import java.io.IOException;
import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;

import javafx.scene.text.Text;
import sales.Product;
import sales.Purchase;



public class NewSalesOfProductsController extends Loader {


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
    
    @FXML
    private TextField weightField;
    
    protected static int currentTransactionID;
    
    protected static boolean isEditing = false;
    
    
    
    public void setTransactionID(int transactionID) {
    	transactionIDField.setText(Integer.toString(transactionID));
    }
    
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
    
    public void setWeight(int weight) {
    	weightField.setText(Integer.toString(weight));
    }
  
/**
 * Method that saves the information written on fields into the Saleable array	    
 * @throws IOException
 */   
    public void saveButtonClicked() throws IOException {
    	

    	
 
    // create a Saleable item

    	Loader.saleablesSales.add(new Product(
    			Integer.parseInt(priceField.getText()),
    			Integer.parseInt(weightField.getText())));
    	
		if (isEditing) {	
			Loader.purchasesSales.remove(currentTransactionID);
	
			isEditing = false;
			
		    // create a Purchase item 

	    	Loader.purchasesSales.put((int)currentTransactionID	,
	    			new Purchase(Loader.saleablesSales.getLast(),
	    					Integer.parseInt(quantityField.getText()),
	    					(int)currentTransactionID, //get the current size (when starts it is zero) and add 1 
	    					dateSelector.getValue(),
	    					descriptionField.getText(), whoIsSelected));

		}else {
		    // create a Purchase item 

	    	Loader.purchasesSales.put((Loader.purchasesSales.size()+Loader.purchasesPurchase.size()+refunds.size()+1),
	    			new Purchase(Loader.saleablesSales.getLast(),
	    					Integer.parseInt(quantityField.getText()),
	    					(Loader.purchasesSales.size()+Loader.purchasesPurchase.size()+refunds.size()+1), //get the current size (when starts it is zero) and add 1 
	    					dateSelector.getValue(),
	    					descriptionField.getText(), whoIsSelected));
		}
		
	


    		menuController.newSaleOfProductsClicked();  // closes the window and return to main table
    };
/**
 * Method that returns back to previous screen when cancel button is clicked
 * @throws IOException
 */
    public void cancelButtonClicked() throws IOException {
    	
    	menuController.newSaleOfProductsClicked();
    	isEditing = false;
    	
    }
/**
 * Method that initialise this controller when initialised at the first time
 */
	public void initialize() {
		transactionIDField.setText(Integer.toString(Loader.purchasesSales.size()+Loader.purchasesPurchase.size()+refunds.size() +1));
		setNewSalesOfProductsController(this);
	}
	

}
