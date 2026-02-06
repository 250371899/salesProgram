package sales;

import java.time.LocalDate;

public class Purchase extends Transaction {
	
	private Saleable item;
	private int quantity;
	private String description;
	private String customer;
	
	
	public Purchase(Saleable item, int quantity, int transactionID, LocalDate date, String description, String customer) {
		super(item.getPrice() * quantity, transactionID, date, description);
		this.description = description;
		this.item = item;
		this.quantity = quantity;
		this.customer = customer;
	}
	
/**
 * Method to get the customer who this transactions belongs to 	
 * @return customer
 */
public String getCustomer() {
	return customer;
}
/**
 * Method to get the description of the purchase	
 */
	public String getDescription() {
		return description;
	}

/**
 * Method to set the description of the purchase
 */
	public void setDescription(String description) {
		this.description = description;
	}

/**
 * Method to get the id of the purchase
 * @return getTransaction
 */
	public int getId() {
		return super.getTransactionID();
	}
/**
 * Method to get the Saleable object
 * @return Saleable object
 */
	public Saleable getItem() {
		return item;
	}
/**
 * Method to set the object to Saleable class
 * @param item
 */
	public void setItem(Saleable item) {
		this.item = item;
	}
/**
 * Method to get the quantity of the purchase
 * @return quantity
 */
	public int getQuantity() {
		return quantity;
	}
/**
 * Method to set the quantity of the purchase
 * @param quantity
 */
	public void setQuantity(int quantity) {
		this.quantity = quantity;
	}
/**
 * Method to get the weight of the purchase
 * @return weight
 */
	public int getWeight() {
		
		if(item instanceof Product) {
			
			return ((Product) item).getWeight();
		}else
		{
			return 0;
		}
	}
/**
 * Method to set the weight of the purchase
 * @param weight
 */
	public void setWeight(int weight) {
		if (item instanceof Product) {
			((Product) item).setWeight(weight);
		}
	}




	

	
}
