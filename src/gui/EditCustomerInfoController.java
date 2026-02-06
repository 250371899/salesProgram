package gui;

import java.io.IOException;

import javafx.fxml.FXML;
import javafx.scene.control.TextField;

public class EditCustomerInfoController extends Loader {
	
    @FXML
    private TextField customerAddressField;

    @FXML
    private TextField customerNameField;

    @FXML
    private TextField customerPhoneField;
    
    protected int position;
    
    
    public void setPosition(int position) {
    	
    	this.position = position;
    }
/**
 * A method to save the information added on screen of the customer
 * @throws IOException
 */
    
	public void save() throws IOException {
		
	
		CustomersController.customers.get(position).setName(customerNameField.getText());
		CustomersController.customers.get(position).setAddress(customerAddressField.getText());
		CustomersController.customers.get(position).setPhone(customerPhoneField.getText());
	
		
		menuController.customersButtonClicked();
		
	}
/**
 * A method when clicked cancel to return back to main screen	
 * @throws IOException
 */
	public void cancel() throws IOException {
		
		menuController.customersButtonClicked();
		
	}
/*
 * A method to initialise the editCustomerInfoController when initialised 	
 */
	public void initialize() {
		
		customerNameField.setText(CustomersController.customers.get(position).getName());
		customerAddressField.setText(CustomersController.customers.get(position).getAddress());
		customerPhoneField.setText(CustomersController.customers.get(position).getPhone());
		
		setEditCustomerInfoController(this);
		
	}
	

}
