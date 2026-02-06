package sales;

import static org.junit.Assert.*;



import java.time.LocalDate;

import org.junit.Test;

public class TestCustomer {
	
	private static int transactionID = 0;
	private LocalDate today = LocalDate.now();
	
	// Testing the correct total for a customer with no transactions
	@Test
	public void firstTest() {
		Customer c1 = new Customer(transactionID++, "FirstCustomer", "address", "0116054245");
		assertEquals(0, c1.getTotal());
	}

	// Testing a customer with only Purchase transactions
	@Test
	public void secondTest() {

		Customer c2 = new Customer(transactionID++,"secondCustomer","address","0116054245");

		Saleable item = new Product(100, 2000);	
		
		Transaction t1 = new Purchase (item, 1, transactionID++, today, "bought something heavy", "customer name");
		
		c2.transact(t1);
		
		assertEquals(100, c2.getTotal());
		
		Saleable item2 = new Service(100);
	
		Transaction t2 = new Purchase(item2, 1, transactionID++, today, "bough a service", "customer name");
		
		c2.transact(t2);

		assertEquals(200, c2.getTotal());
		
		
	}
	
	//Testing a customer with only Refund transactions 
	@Test
	public void thirdTest() {

		Customer c3 = new Customer(transactionID++, "ThirdCustomer", "address", "0116054245");

		Transaction t1 = new Refund("refund something", 100, transactionID++, today, "customer name");
		
		c3.transact(t1);
		
		Transaction t2 = new Refund("refund something else", 200, transactionID++, today, "customer name");
		
		c3.transact(t2);
		
		assertEquals(-300,c3.getTotal());
		
	}
	
	// Testing  a customer with a combination of transaction type
	@Test
	public void forthTest() {
		
		Customer c4 = new Customer(transactionID++, "ForthCustomer", "address", "0116054245");
		
		Saleable item = new Product(100, 2000);	
		
		Transaction t1 = new Purchase (item, 1, transactionID++, today, "bought something heavy", "customer name");
		
		c4.transact(t1);
		
		Transaction t2 = new Refund("refund something", 100, transactionID++, today, "customer name");
		
		c4.transact(t2);
		
		assertEquals(0, c4.getTotal());
		
	}
	

	// Testing when product weight is less than 100 
	@Test
	public void fifthTest() {
		Customer c5 = new Customer(transactionID++, "FifthCustomer", "address", "0116054245");
		
		Product item = new Product(100, 99);	
		

		
		assertEquals(0, item.calculateDelivery() );
	}
	
	// Testing when product weight is over 100 but less than 1000
	@Test
	public void sixthTest() {
		Customer c6 = new Customer(transactionID++, "SixthCustomer", "address", "0116054245");
		
		Product item = new Product(100,999);	

		assertEquals((999 * 20), item.calculateDelivery() );
	}
	
	// Testing when product weight is over 1000
	@Test
	public void seventhTest() {
		Customer c5 = new Customer(transactionID++, "SeventhCustomer", "address", "0116054245");
		
		Product item = new Product(100, 10000);	
		
		assertEquals((( 1000 * 20) + (9000 * 10)), item.calculateDelivery() );
	}
		

}
