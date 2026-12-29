

/**
 * @author natnaeldesale_26
 * @version 1.0
 * @created 13-Dec-2026 4:33:47 PM
 */
public class CartItem {

	private Integer cartItemId;
	private Integer quantity;
	private Decimal unitPrice;
	public Product m_Product;

	public CartItem(){

	}

	public void finalize() throws Throwable {

	}
	public Decimal calculateSubtotal(){
		return 0;
	}
}//end CartItem