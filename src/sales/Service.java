package sales;

public class Service implements Saleable {
	
	private int price;
	
	public Service(int price) {
		this.price = price;
	}
/**
 * Method to get the price of the service
 */
	public int getPrice() {
		
		return price;
	}
/**
 * Method to set the price of the service
 * @param price
 */
	public void setPrice(int price) {
		this.price = price;
	}
	
	
}
