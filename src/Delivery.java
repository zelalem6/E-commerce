

/**
 * @author natnaeldesale_26
 * @version 1.0
 * @created 13-Dec-2026 4:29:02 PM
 */
public class Delivery {

	private Integer deliveryId;
	private Date assignedDate;
	private Date deliveredDate;
	private DeliveryStatus status;
	private String failureReason;
	private Boolean receiptConfirmed;
	public DeliveryPersonnel m_DeliveryPersonnel;
	public VendorOrder m_VendorOrder;

	public Delivery(){

	}

	public void finalize() throws Throwable {

	}
	public void assignDelivery(){

	}

	public void updateStatus(){

	}

	public void confirmStatus(){

	}

	public void reportFailure(){

	}
}//end Delivery