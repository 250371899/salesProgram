
package sales;

import java.util.ArrayList;

public class Customer {
	
	private ArrayList<Transaction> transactions;
	
	private String name;
	
	private String address;
	
	private String phone;
	
	private int id;
	
	public Customer(int id, String name, String address, String phone) {
		this.id = id;
		this.name = name;
		this.address = address;
		this.phone = phone;
	    this.transactions = new ArrayList<>();
	}
	
/**
 * Method getter to get the id of the transaction	
 * @return id
 */
	public int getID() {
		return id;
	}
/**
 * Method to get the name of the customer
 * @return name
 */
	public String getName() {
		return name;
	}

/**
 * Method to set the name of the customer
 * @param name
 */

	public void setName(String name) {
		this.name = name;
	}

/**
 * Method to get the address of the customer
 * @return address
 */

	public String getAddress() {
		return address;
	}

/**
 * Method to set the address of the customer
 * @param address
 */

	public void setAddress(String address) {
		this.address = address;
	}


/**
 * Method to get the phone of the customer
 * @return phone
 */
	public String getPhone() {
		return phone;
	}

/**
 * Method to set the customer phone
 * @param phone
 */

	public void setPhone(String phone) {
		this.phone = phone;
	}


/**
 * Method to process a transaction (purchase or refund)
 * @param transaction
 */
	public void transact(Transaction transaction) {
		transactions.add(transaction);
	}

/**
 * Method to clear the transactions of the client
 */
	public void clearTransaction() {
		transactions.clear();
	}
	
/**
 * Method to get the total amount of both purchases and refunds made by customer
 * @return
 */
	public int getTotal() {
		
		if (transactions != null) {
			int total = 0;
			
			for (int i = 0; i < transactions.size(); i++) {
				
				total += transactions.get(i).getValue();
			}
			
			return total;
		}else {
			return 0;
		}
	}

/**
 * Method to get the transaction arraylist of the customer
 * @return
 */
	public ArrayList<Transaction> getTransactions() {
		return transactions;
	}
/**
 * Method to set the transaction arraylist of the customer
 * @param transactions
 */
	public void setTransactions(ArrayList<Transaction> transactions) {
		this.transactions = transactions;
	}
	
	

}
