import java.math.BigDecimal;

/**
 * @version 1.0
 * @created 13-Dec-2026 4:30:42 PM
 */
public class Product {

    private Integer productId;
    private String name;
    private String description;
    private BigDecimal price;
    private Integer stockQuantity;
    private ProductStatus status;
    private Catagory m_Catagory;

    public Product() {
    }

    public Product(Integer productId, String name) {
        this.productId = productId;
        this.name = name;
    }

    public void finalize() throws Throwable {
    }

    public void addProduct() {
    }

    public void updateProduct() {
    }

    public void removeProduct() {
    }

    /** @param quantity */
    public Boolean checkAvailability(Integer quantity) {
        return false;
    }

    public Integer getProductId() { 
        return productId; 

    }
    public void setProductId(Integer productId) {
         this.productId = productId;
         }
    public String getName() { 
        return name; 

    }
    public void setName(String name) { 
        this.name = name; 
    }
    public String getDescription() {
         return description; 

    }
    public void setDescription(String description) {
         this.description = description; }
    public BigDecimal getPrice() { return price; 

    }
    public void setPrice(BigDecimal price) {
         this.price = price; 
        }
    public Integer getStockQuantity() { 
        return stockQuantity; }
    public void setStockQuantity(Integer stockQuantity) {
         this.stockQuantity = stockQuantity; 
        }
    public ProductStatus getStatus() { 
        return status;

     }
    public void setStatus(ProductStatus status) { 
        this.status = status; 
    }
    public Catagory getCatagory() { 
        return m_Catagory; 

    }
    public void setCatagory(Catagory catagory) { 
        this.m_Catagory = catagory; 
    }
}
