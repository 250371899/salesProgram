package sales;

import java.time.LocalDate;

public class Refund extends Transaction {

	private String reason;
	
	private String customer;
	
	public Refund(String reason, int value, int transactionID, LocalDate date, String customer) {
		
		super(-value, transactionID, date, reason);
		
		this.customer = customer;
		
		this.reason = reason;
	}
/**
 * Method to get who this transaction belongs to	
 * @return customer
 */
	public String getCustomer() {
		return customer;
	}
/**
 * Method to get the reason of refund
 * @return
 */
	public String getReason() {
		return reason;
	}
/**
 * Method to set the reason of refund
 * @param reason
 */
	public void setReason(String reason) {
		this.reason = reason;
	}
	

	
}
