

/**
 * @author natnaeldesale_26
 * @version 1.0
 * @created 13-Dec-2026 4:44:27 PM
 */
public class VendorOrder {

	private Integer vendorOrder;
	private Decimal subtotal;
	private OrderStatus status;
	private Decimal earningAmount;
	public OrderItem m_OrderItem;

	public VendorOrder(){

	}

	public void finalize() throws Throwable {

	}
	public void updateStatus(){

	}

	public Decimal calculateSubtotal(){
		return 0;
	}
}//end VendorOrder