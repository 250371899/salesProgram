package gui;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;

import javafx.fxml.FXMLLoader;
import sales.Customer;
import sales.Purchase;
import sales.Refund;
import sales.Saleable;


public abstract class Loader {

	protected static MainController mainController;
	
	protected static MenuController menuController;
	
	protected static CustomersController customersController;

	protected static SalesOfServicesController salesOfServicesController;
	
	protected static SalesOfProductsController salesOfProductsController;
	
	protected static NewSalesOfProductsController newSalesOfProductsController;
	
	protected static NewSalesOfServicesController newSalesOfServicesController;

	protected static PurchasesOfProductsController purchasesOfProductsController;
	
	protected static PurchasesOfServicesController purchasesOfServicesController;
	
	protected static NewPurchasesProductsController newPurchasesProductsController;
	
	protected static NewPurchasesServicesController newPurchasesServicesController;
	
	protected static EditCustomerInfoController editCustomerInfoController;
	
	protected static TotalAmountPopUpController totalAmountPopUpController;
	
	protected static NewRefundsController newRefundsController;
	
	protected static RefundsController refundsController;

    protected static List<Saleable> saleablesPurchase = new ArrayList<>();
    
    protected static List<Saleable> saleablesSales = new ArrayList<>();	
    
    protected static List<Refund> refundsList = new ArrayList<>();
    
    protected static HashMap <Integer, Refund> refunds = new HashMap<>();
    
    protected static HashMap<Integer, Purchase> purchasesSales = new HashMap<>();
    
    protected static HashMap<Integer, Purchase> purchasesPurchase = new HashMap<>();
    
    protected static HashMap<String, Customer> customers = new HashMap<>();
   
    protected static String whoIsSelected;
    
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param refundsController
 */
    
    public static void setRefundsController(RefundsController refundsController) {
    	
    	Loader.refundsController = refundsController;
    }
 
/***
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param newRefundsController
 */
    public static void setNewRefundsController(NewRefundsController newRefundsController) {
    	Loader.newRefundsController = newRefundsController;
    }
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code	
 * @param totalAmountPopUpController
 */
    public static void setTotalAmountPopUpController(TotalAmountPopUpController totalAmountPopUpController) {
    	Loader.totalAmountPopUpController = totalAmountPopUpController;
    	
    }
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 */
    public static void setEditCustomerInfoController(EditCustomerInfoController editCustomerInfoController) {
    	Loader.editCustomerInfoController = editCustomerInfoController;
    }
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code	
 * @param customersController
 */
    public static void setCustomersController(CustomersController customersController) {
    	Loader.customersController = customersController;
    }

/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code	
 */
	public static void setMainController(MainController mainController) {
		Loader.mainController = mainController;
	}
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param menuController
 */
	public static void setMenuController(MenuController menuController) {
		Loader.menuController = menuController;
	}
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param salesOfServicesController
 */
	public static void setSalesOfServicesController(SalesOfServicesController salesOfServicesController) {
		Loader.salesOfServicesController = salesOfServicesController;
	}
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param salesOfProductsController
 */
	public static void setSalesOfProductsController(SalesOfProductsController salesOfProductsController) {
		Loader.salesOfProductsController = salesOfProductsController;
	}
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param newSalesOfProductsController
 */
	public static void setNewSalesOfProductsController(NewSalesOfProductsController newSalesOfProductsController) {
		Loader.newSalesOfProductsController = newSalesOfProductsController;
	}
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param newSalesOfServicesController
 */
	public static void setNewSalesOfServicesController(NewSalesOfServicesController newSalesOfServicesController) {
		Loader.newSalesOfServicesController = newSalesOfServicesController;
	}
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param purchasesOfProductsController
 */
	public static void setPurchasesOfProductsController(PurchasesOfProductsController purchasesOfProductsController) {
		Loader.purchasesOfProductsController = purchasesOfProductsController;
	}
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param purchasesOfServicesController
 */
	public static void setPurchasesOfServicesController(PurchasesOfServicesController purchasesOfServicesController) {
		Loader.purchasesOfServicesController = purchasesOfServicesController;
	}
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param newPurchasesProductsController
 */
	public static void setNewPurchasesProductsController(NewPurchasesProductsController newPurchasesProductsController) {
		Loader.newPurchasesProductsController = newPurchasesProductsController;
	}
/**
 * A method that allows you to set up this controller so that you can easily access it from throughout the code
 * @param newPurchasesServicesController
 */
	public static void setNewPurchasesServicesController(NewPurchasesServicesController newPurchasesServicesController) {
		Loader.newPurchasesServicesController = newPurchasesServicesController;
	}
/**
 * A method that simplifies loading a fxml resource  
 * @param resource
 * @return FXML resource
 * @throws IOException
 */
	public FXMLLoader loadFXMLResources(String resource) throws IOException {
		
		return new FXMLLoader (getClass().getResource(resource));
		
		
	}












	
	
	




}
