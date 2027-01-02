import java.math.BigDecimal;

/**
 * @version 1.0
 * @created 13-Dec-2026 4:31:54 PM
 */
public class ShoppingCart {

    private Integer cartId;
    private BigDecimal totalAmount;
    private CartItem m_CartItem;

    public ShoppingCart() {
    }

    public ShoppingCart(Integer cartId, BigDecimal totalAmount) {
        this.cartId = cartId;
        this.totalAmount = totalAmount;
    }

    public void finalize() throws Throwable {
    }

    /** @param product @param quantity */
    public void addItem(Product product, Integer quantity) {
    }

    /** @param productId @param quantity */
    public void updateQuantity(Integer productId, Integer quantity) {
    }

    /** @param productId */
    public void removeItem(Integer productId) {
    }

    public BigDecimal calculateTotal() {
        return BigDecimal.ZERO;
    }

    public void clearCart() {
    }

    public Integer getCartId() { 
        return cartId; 

    }
    public void setCartId(Integer cartId) { 
        this.cartId = cartId;
    }
    public BigDecimal getTotalAmount() {
         return totalAmount; 
        }
    public void setTotalAmount(BigDecimal totalAmount) { 
        this.totalAmount = totalAmount; 
    }
    public CartItem getCartItem() { 
        return m_CartItem; 

    }
    public void setCartItem(CartItem cartItem) {
         this.m_CartItem = cartItem;
         }
}