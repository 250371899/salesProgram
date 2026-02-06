package sales;

import java.time.LocalDate;

public abstract class Transaction{
	
	protected int value;
	private int transactionID;
	private LocalDate date;
	private String description;
	

	public Transaction(int value, int transactionID, LocalDate date, String description) {
		this.value = value;
		this.date = date;
		this.transactionID = transactionID;
		this.description = description;

	}
/**
 * Method to get the value of the transaction	
 * @return value
 */
	public int getValue() {
		return value;
	}

/**
 * Method to set the value of the transaction
 * @param value
 */
	public void setValue(int value) {
		this.value = value;
	}
/**
 * Method to get the transaction id of the transaction
 * @return transactionID
 */
	public int getTransactionID() {
		return transactionID;
	}
/**
 * Method to set the transaction id of the transaction
 * @param transactionID
 */
	public void setTransactionID(int transactionID) {
		this.transactionID = transactionID;
	}
/**
 * Method to get the date of the transaction
 * @return
 */
	public LocalDate getDate() {
		return date;
	}
/**
 * Method to set the date of the transaction
 * @param date
 */
	public void setDate(LocalDate date) {
		this.date = date;
	}
/**
 * Method to get the description of the transaction
 * @return description
 */
	public String getDescription() {
		return description;
	}
/**
 * Method to set the description of the transaction
 */
	public void setDescription(String description) {
		this.description = description;
	}
	
	


}
