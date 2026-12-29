

/**
 * @author natnaeldesale_26
 * @version 1.0
 * @created 13-Dec-2026 4:31:38 PM
 */
public class Order {

	private Integer orderId;
	private Date orderDate;
	private Decimal totalAmount;
	private OrderStatus status;
	public Customer m_Customer;
	public Address m_Address;
	public Payment m_Payment;
	public VendorOrder m_VendorOrder;

	public Order(){

	}

	public void finalize() throws Throwable {

	}
	public void placeOrder(){

	}

	public Decimal calculateTotal(){
		return 0;
	}

	public Boolean cancelOrder(){
		return false;
	}

	public void viewOrderDetails(){

	}
}//end Order