import java.math.BigDecimal;
import java.util.Date;

/**
 * @version 1.0
 * @created 13-Dec-2026 4:32:39 PM
 */
public class Payment {

    private Integer paymentId;
    private BigDecimal amount;
    private Date paymentDate;
    private String transactionReferences;
    private PaymentStatus status;
    private RefundRequest m_RefundRequest;

    public Payment() {
    }

    public Payment(Integer paymentId, BigDecimal amount) {
        this.paymentId = paymentId;
        this.amount = amount;
    }

    public void finalize() throws Throwable {
    }

    public void initiatePayment() {
    }

    public void updatePaymentStatus() {
    }

    public void viewPaymentDetails() {
    }

    public Integer getPaymentId() { 
        return paymentId; 
    }
    public void setPaymentId(Integer paymentId) { 
        this.paymentId = paymentId; 
    }
    public BigDecimal getAmount() {
         return amount; 
        }
    public void setAmount(BigDecimal amount) {
         this.amount = amount; 
        }
    public Date getPaymentDate() { 
        return paymentDate; 

    }
    public void setPaymentDate(Date paymentDate) {
         this.paymentDate = paymentDate;
         }
    public String getTransactionReferences() {
         return transactionReferences;
         }
    public void setTransactionReferences(String transactionReferences) { 
        this.transactionReferences = transactionReferences; 
    }
    public PaymentStatus getStatus() { 
        return status;

     }
    public void setStatus(PaymentStatus status) {
         this.status = status; }
    public RefundRequest getRefundRequest() {
         return m_RefundRequest;
         }
    public void setRefundRequest(RefundRequest refundRequest) {
         this.m_RefundRequest = refundRequest;
        }
}