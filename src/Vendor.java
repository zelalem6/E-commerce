

/**
 * @author natnaeldesale_26
 * @version 1.0
 * @created 13-Dec-2026 4:44:15 PM
 */
public class Vendor extends User {

	private String businessName;
	private ApplicationStatus applicationStatus;
	private Integer storeName;
	private String storeDescription;
	private StoreStatus storeStatus;
	public Product m_Product;
	public VendorOrder m_VendorOrder;
	public VendorWallet m_VendorWallet;

	public Vendor(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}
	public void submitApplication(){

	}

	public void manageStorefront(){

	}

	public void manageProduct(){

	}

	public void viewVendorOrders(){

	}

	public void updateOrderStatus(){

	}

	public void requestOrderStatus(){

	}

	/**
	 * 
	 * @param amount
	 */
	public void requestCashout(Decimal amount){

	}
}//end Vendor