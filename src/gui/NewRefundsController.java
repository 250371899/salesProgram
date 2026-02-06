package gui;

import java.io.IOException;
import java.time.LocalDate;

import javafx.fxml.FXML;
import javafx.scene.control.DatePicker;
import javafx.scene.control.TextField;
import javafx.scene.text.Text;

import sales.Refund;

public class NewRefundsController extends Loader	{


    @FXML
    private DatePicker dateSelector;

    @FXML
    private TextField reasonField;

    @FXML
    private TextField priceField;

    @FXML
    private TextField quantityField;

    @FXML
    private Text transactionIDField;
    
    protected static int currentTransactionID;
    
    protected static boolean isEditing = false;
/**
 * Method that saves the information written on fields into the Saleable array	    
 * @throws IOException
 */ 
    public void save() throws IOException {
    	
    	
    	if(isEditing) {
    		
    		Loader.refunds.remove(currentTransactionID);
    		
    		isEditing = false;
    		
    		Loader.refunds.put((int) currentTransactionID, new Refund(reasonField.getText(), 
					Integer.parseInt(priceField.getText()),
					(int) currentTransactionID,
					dateSelector.getValue(), whoIsSelected
							));
			
   
    	}else {

    		Loader.refunds.put((Loader.purchasesSales.size()+Loader.purchasesPurchase.size()+refunds.size()+1), new Refund(reasonField.getText(), 
					Integer.parseInt(priceField.getText()),
					(Loader.purchasesSales.size()+Loader.purchasesPurchase.size()+refunds.size()+1),
					dateSelector.getValue(),
					whoIsSelected
							));
		
    	}
    	
    	menuController.refund();
    						
    	
    }
/**
 * Method that returns back to previous screen when cancel button is clicked
 * @throws IOException
 */   
    public void cancel() throws IOException {
    	
    	menuController.refund();
    	
    }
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
    
    public void setDescriptionField(String reason) {
    	
    	reasonField.setText(reason);
    }
    
    public void setPriceField(int price) {
    	priceField.setText(Integer.toString(price));
    }
    
/**
 * Method that initialise this controller 
 */
	public void initialize() {
		transactionIDField.setText(Integer.toString(Loader.purchasesSales.size()+Loader.purchasesPurchase.size()+refunds.size() +1));
    	Loader.setNewRefundsController(this);
    	
    }

    
    
    
    
}
