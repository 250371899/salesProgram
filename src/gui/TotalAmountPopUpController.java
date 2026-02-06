package gui;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.text.Text;

public class TotalAmountPopUpController extends Loader {

    @FXML
    private Text amountField;

    @FXML
    private Text customerNameField;
    
    
    public void okClicked() throws IOException {
    	
    	menuController.customersButtonClicked();
    	
    }
    
    public void setAmountField(int amount) {
    	this.amountField.setText(Integer.toString(amount));
    	
    }
    public void setCustomerNameField(String name) {
    	this.customerNameField.setText(name);
    	
    }
    
/**
 * Method that initialise the total amount pop up controller
 */
    public void initialize() {
    	
    	setTotalAmountPopUpController(this);
    	
    
    	
    }
}
