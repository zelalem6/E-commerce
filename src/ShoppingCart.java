

/**
 * @author natnaeldesale_26
 * @version 1.0
 * @created 13-Dec-2026 4:31:54 PM
 */
public class ShoppingCart {

	private Integer cartId;
	private Decimal totalAmount;
	public CartItem m_CartItem;

	public ShoppingCart(){

	}

	public void finalize() throws Throwable {

	}
	/**
	 * 
	 * @param product
	 * @param quantity
	 */
	public void addItem(Product product, Integer quantity){

	}

	/**
	 * 
	 * @param productId
	 * @param quantity
	 */
	public void updateQuantity(Integer productId, Integer quantity){

	}

	/**
	 * 
	 * @param productId
	 */
	public void removeItem(Integer productId){

	}

	public Decimal calculateTotal(){
		return 0;
	}

	public void clearCart(){

	}
}//end ShoppingCart