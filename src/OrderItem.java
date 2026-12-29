

/**
 * @author natnaeldesale_26
 * @version 1.0
 * @created 13-Dec-2026 4:32:57 PM
 */
public class OrderItem {

	private Integer orderItemId;
	private Integer quantity;
	private Decimal unitPrice;
	public Product m_Product;

	public OrderItem(){

	}

	public void finalize() throws Throwable {

	}
	public Decimal calculateSubtotal(){
		return 0;
	}
}//end OrderItem