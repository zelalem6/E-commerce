

/**
 * @author natnaeldesale_26
 * @version 1.0
 * @created 13-Dec-2026 4:22:01 PM
 */
public class Customer extends User {

	public ProductReview m_ProductReview;
	public ShoppingCart m_ShoppingCart;
	public Address m_Address;

	public Customer(){

	}

	public void finalize() throws Throwable {
		super.finalize();
	}
	/**
	 * 
	 * @param product
	 * @param quantity
	 */
	public void addToCart(Product product, Integer quantity){

	}

	public Order checkout(){
		return null;
	}

	/**
	 * 
	 * @param orderId
	 */
	public Boolean cancelOrder(Integer orderId){
		return false;
	}

	/**
	 * 
	 * @param orderID
	 */
	public void trackDelivery(Integer orderID){

	}

	/**
	 * 
	 * @param deliveryID
	 */
	public void confirmRecipt(Integer deliveryID){

	}

	/**
	 * 
	 * @param payementId
	 */
	public void requestRefund(Integer payementId){

	}

	/**
	 * 
	 * @param product
	 */
	public void submitReview(Product product){

	}
}//end Customer