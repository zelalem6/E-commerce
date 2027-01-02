import java.util.Date;

/**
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
    private DeliveryPersonnel m_DeliveryPersonnel;
    private VendorOrder m_VendorOrder;

    public Delivery() {
    }

    public Delivery(Integer deliveryId, Date assignedDate) {
        this.deliveryId = deliveryId;
        this.assignedDate = assignedDate;
    }

    public void finalize() throws Throwable {
    }

    public void assignDelivery() {
    }

    public void updateStatus() {
    }

    public void confirmStatus() {
    }

    public void reportFailure() {
    }

    public Integer getDeliveryId() {
         return deliveryId;
         }
    public void setDeliveryId(Integer deliveryId) { 
        this.deliveryId = deliveryId;
     }
    public Date getAssignedDate() {
         return assignedDate; 
        }
    public void setAssignedDate(Date assignedDate) {
         this.assignedDate = assignedDate; 
        }
    public Date getDeliveredDate() { return deliveredDate; 

    }
    public void setDeliveredDate(Date deliveredDate) {
         this.deliveredDate = deliveredDate;
         }
    public DeliveryStatus getStatus() { 
        return status;
     }
    public void setStatus(DeliveryStatus status) { 
        this.status = status;
     }
    public String getFailureReason() {
         return failureReason; 
        }
    public void setFailureReason(String failureReason) {
         this.failureReason = failureReason;
         }
    public Boolean getReceiptConfirmed() { 
        return receiptConfirmed; 
    }
    public void setReceiptConfirmed(Boolean receiptConfirmed) { 
        this.receiptConfirmed = receiptConfirmed; 
    }
    public DeliveryPersonnel getDeliveryPersonnel() { 
        return m_DeliveryPersonnel;
     }
    public void setDeliveryPersonnel(DeliveryPersonnel deliveryPersonnel) { 
        this.m_DeliveryPersonnel = deliveryPersonnel; 
    }
    public VendorOrder getVendorOrder() { 
        return m_VendorOrder;
     }
    public void setVendorOrder(VendorOrder vendorOrder) {
         this.m_VendorOrder = vendorOrder;
         }
}
