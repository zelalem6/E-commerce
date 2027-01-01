import java.util.Date;
import java.math.BigDecimal;

/**
 * @version 1.0
 * @created 13-Dec-2026 4:31:38 PM
 */
public class Order {

    private Integer orderId;
    private Date orderDate;
    private BigDecimal totalAmount;
    private OrderStatus status;
    private Customer m_Customer;
    private Address m_Address;
    private Payment m_Payment;
    private VendorOrder m_VendorOrder;

    public Order() {
    }

    public Order(Integer orderId, Date orderDate) {
        this.orderId = orderId;
        this.orderDate = orderDate;
    }

    public void finalize() throws Throwable {
    }

    public void placeOrder() {
    }

    public BigDecimal calculateTotal() {
        return BigDecimal.ZERO;
    }

    public Boolean cancelOrder() {
        return false;
    }

    public void viewOrderDetails() {
    }

    public Integer getOrderId() {
         return orderId; 
        }
    public void setOrderId(Integer orderId) { 
        this.orderId = orderId;
     }
    public Date getOrderDate() {
         return orderDate; }
    public void setOrderDate(Date orderDate) { 
        this.orderDate = orderDate; 
    }
    public BigDecimal getTotalAmount() {
         return totalAmount;
         }
    public void setTotalAmount(BigDecimal totalAmount) {
         this.totalAmount = totalAmount;
         }
    public OrderStatus getStatus() {
         return status;
         }
    public void setStatus(OrderStatus status) {
         this.status = status;
         }
    public Customer getCustomer() { 
        return m_Customer; 
    }
    public void setCustomer(Customer customer) { 
        this.m_Customer = customer;
     }
    public Address getAddress() { 
        return m_Address;

     }
    public void setAddress(Address address) {
         this.m_Address = address;
         }
    public Payment getPayment() {
         return m_Payment; }
    public void setPayment(Payment payment) {
         this.m_Payment = payment; 
        }
    public VendorOrder getVendorOrder() {
         return m_VendorOrder;
         }
    public void setVendorOrder(VendorOrder vendorOrder) { 
        this.m_VendorOrder = vendorOrder;
     }
}
