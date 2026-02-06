package sales;

public class Product implements Saleable{
	
	private int price;
	private int weight;
	
	public Product(int price, int weight) {
		this.price = price;
		this.weight = weight;
	}
/**
 * Method to calculate the cost of delivery	
 * @return deliveryCost
 */
	public int calculateDelivery() {
		
		int deliveryCost;
		
		if(weight < 1000 & weight >= 100) {
			deliveryCost = weight * 20;
		}else if(weight >=1000) {
			deliveryCost = 1000 * 20;
			deliveryCost += (weight - 1000) * 10;
		}else {
			deliveryCost = 0;
		}
		
		return deliveryCost;
	}
/**
 * Method to get the price of the product
 */
	public int getPrice() {
		
		return price;
	}
/**
 * Method to set the price of the product
 * @param price
 */
	public void setPrice(int price) {
		this.price = price;
	}
/**
 * Method to get the weight of the product
 * @return
 */
	public int getWeight() {
		return weight;
	}
/**
 * Method to set the weight of the product
 * @param weight
 */
	public void setWeight(int weight) {
		this.weight = weight;
	}



	
}
